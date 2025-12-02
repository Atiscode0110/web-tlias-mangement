package com.lyj.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

//@Aspect
@Component
@Slf4j
public class TimeAspect {
    //@Around("execution(* com.lyj.service.impl.*.*(..))")
    @Around("@annotation(com.lyj.anno.MyLog)")
    public Object recordTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long begin = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();

        log.info("{}方法耗时: {} ms",joinPoint.getSignature().getName(),end - begin);
        return result;
    }
}
