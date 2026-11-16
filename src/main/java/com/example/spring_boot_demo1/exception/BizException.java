package com.example.spring_boot_demo1.exception;

import com.example.spring_boot_demo1.common.ResultCode;

public class BizException extends RuntimeException{
    private final Integer code;

    public  BizException(ResultCode resultCode){
        super(resultCode.getMsg());
        this.code=resultCode.getCode();
    }

    public Integer getCode(){
        return  code;
    }
}
