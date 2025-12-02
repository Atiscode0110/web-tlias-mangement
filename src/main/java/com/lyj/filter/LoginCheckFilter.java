package com.lyj.filter;

import com.alibaba.fastjson2.JSON;
import com.lyj.pojo.Result;
import com.lyj.utils.JwtUtils;
import org.springframework.util.StringUtils;
import lombok.extern.slf4j.Slf4j;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

//@WebFilter(urlPatterns = "/*")
@Slf4j
public class LoginCheckFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //第一步，向下转型，并获取url
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse resp = (HttpServletResponse) servletResponse;
        String url = req.getRequestURI().toString();

        //第二步，看看是不是登录操作，如果是就直接放行
        if (url.contains("/login")) {
            log.info("这是一个登录操作{}",url);
            filterChain.doFilter(servletRequest, servletResponse);
            return;//这里就直接退出了
        }

        //第三步，获取请求头中的JWT令牌
        String jwt = req.getHeader("token");

        //第四步，判断jwt令牌是否为空
        if(!StringUtils.hasLength(jwt)){//这里既判断了null也判断了空串“”
            log.info("响应头为空，直接返回登录页面");
            Result error = Result.error("NOT_LOGIN");
            //手动转换为json格式，原来不需要转是因为注解@ResponseBody会自动转为json格式的
            String notLogin = JSON.toJSONString(error);
            resp.getWriter().write(notLogin);
            return;
        }

        //第五步，判断jwt令牌是否有效,如果失效会抛异常，我们捕获到异常就说明令牌无效
        try {
            JwtUtils.parseJWT(jwt);
        } catch (Exception e) {
            e.printStackTrace();
            log.info("令牌失效，返回登录界面");
            Result error = Result.error("NOT_LOGIN");
            //手动转换为json格式，原来不需要转是因为注解@ResponseBody会自动转为json格式的
            String notLogin = JSON.toJSONString(error);
            resp.getWriter().write(notLogin);
            return;
        }

        //第六步，放行
        log.info("令牌合法，放行");
        filterChain.doFilter(servletRequest, servletResponse);
    }
}
