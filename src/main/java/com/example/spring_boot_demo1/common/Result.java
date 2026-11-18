package com.example.spring_boot_demo1.common;

public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    public Result(){}

    public static <T> Result<T> success(T data){
        Result<T> result=new Result<>();
        result.setCode(200);
        result.setMsg("成功");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> error(Integer code,String msg){
        Result<T> result=new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

    public static <T> Result<T> error(ResultCode resultCode){
        return error(resultCode.getCode(),resultCode.getMsg());
    }

    public Integer getCode(){return  code;}
    public void setCode(Integer code){this.code=code;}

    public String getMsg(){return msg;}
    public void setMsg(String msg){this.msg=msg;}

    public T getData(){return data;}
    public void setData(T data){this.data=data;}
}
