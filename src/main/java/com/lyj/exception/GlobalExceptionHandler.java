package com.lyj.exception;

import com.lyj.pojo.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result ex(Exception ex){
        ex.printStackTrace();//这个就是将错误输出到控制台
        return Result.error("出现未知错误，请联系管理员");
    }

}
