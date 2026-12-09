package com.example.spring_boot_demo1.exception;

import com.example.spring_boot_demo1.common.Result;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.spring_boot_demo1.common.ResultCode;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BizException.class)
    public Result<?> handleBiz(BizException e){
        return Result.error(e.getCode(),e.getMessage());
    }

    @ExceptionHandler (Exception.class)
    public Result<?> handleOther(Exception e){
        return Result.error(ResultCode.SERVER_ERROR);
    }

    @ExceptionHandler (MethodArgumentNotValidException.class)
    public Result<?> handleValid(MethodArgumentNotValidException e){
        String msg=e.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(FieldError::getDefaultMessage)
                .orElse("参数校验失败");
        return Result.error(ResultCode.PARAM_ERROR.getCode(),msg);
    }
}