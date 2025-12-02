package com.lyj.aop;

import com.alibaba.fastjson2.JSON;
import com.lyj.mapper.OperateLogMapper;
import com.lyj.pojo.OperateLog;
import com.lyj.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LogAspect {
    @Autowired
    private HttpServletRequest req;
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.lyj.anno.MyLog)")
    public Object recordLog(ProceedingJoinPoint joinPoint)throws Throwable{
        //获取操作人id
        //1.获取jwt令牌
        String jwt = req.getHeader("token");
        //2.解析得到数据
        Claims claims = JwtUtils.parseJWT(jwt);
        //3.这里使用claims.get("id")获得id，并将之强转为Integer,这里的id就是登录人的id
        Integer operateUser = (Integer) claims.get("id");

        //获取操作时间
        LocalDateTime operateTime = LocalDateTime.now();

        //获取操作类名
        String className = joinPoint.getTarget().getClass().getName();

        //获取方法名
        String methodName = joinPoint.getSignature().getName();

        //获取方法参数
        Object[] args = joinPoint.getArgs();
        String methodParams = Arrays.toString(args);

        //获取运行耗时和返回结果，这里分为是否出现异常，所以要放在try-catch-finally中
        long begin = System.currentTimeMillis();
        Object result = null;
        String returnValue = "";
        boolean isSuccess = false;
        long costTime = 0;
        try {
            // 执行原始方法
            result = joinPoint.proceed();
            returnValue = JSON.toJSONString(result);
            isSuccess = true;

        } catch (Throwable throwable) {
            // 记录异常信息
            returnValue = "Error: " + throwable.getMessage();
            // 重新抛出异常，保持原有业务逻辑
            throw throwable;

        } finally {
            long end = System.currentTimeMillis();
            costTime = end - begin;
            // 确保无论成功失败都会记录日志
            OperateLog log = new OperateLog(null, operateUser, operateTime, className,
                    methodName, methodParams, returnValue, costTime);
            // 如果有状态字段
            // log.setStatus(isSuccess ? "SUCCESS" : "FAILED");
            operateLogMapper.insert(log);
        }

        return result;
    }

}
