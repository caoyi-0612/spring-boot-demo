package com.example.spring_boot_demo1.common;

public enum ResultCode {
    SUCCESS(200,"成功"),
    PARAM_ERROR(400,"参数错误"),
    NOT_FOUND(404,"资源不存在"),
    STOCK_NOT_ENOUGH(4001,"库存不足"),
    ORDER_CANCELLED(4002,"订单已取消"),
    SERVER_ERROR(500,"服务器内部错误"),
    AI_SERVICE_ERROR(5001,"AI服务调用失败");

    private  final Integer code;
    private final String msg;

    ResultCode(Integer code,String msg){
        this.code=code;
        this.msg=msg;
    }
    
    public Integer getCode(){return code;}
    public String getMsg(){return msg;}
}
