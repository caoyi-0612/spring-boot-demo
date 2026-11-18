package com.example.spring_boot_demo1.exception;

import com.example.spring_boot_demo1.common.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BizException.class)
    public Result<?> handleBiz(BizException e){
        return Result.error(e.getCode(),e.getMessage());
    }

    @ExceptionHandler (Exception.class)
    public Result<?> handleOther(Exception e){
        return Result.error(500,"服务器内部错误");
    }
}