package com.example.spring_boot_demo1.aspect;

import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect 
@Component 
public class LogAspect {

    private static final Logger log = LoggerFactory.getLogger(LogAspect.class);

    @Pointcut ("execution(* com.example.spring_boot_demo1.controller..*.*(..))")
    public void  controllerPointcut(){}

    @Around ("controllerPointcut()")
    public Object aroundLog(ProceedingJoinPoint joinPoint) throws Throwable{
        String methodName=joinPoint.getSignature().getName();
        Object[] args=joinPoint.getArgs();

        long startTime=System.currentTimeMillis();
        log.info("【请求进入】方法名：{}，入参：{}", methodName, Arrays.toString(args));

        try{
            Object result=joinPoint.proceed();

            long costTime=System.currentTimeMillis()-startTime;
            log.info("【请求正常结束】方法名：{}，耗时：{}ms", methodName, costTime);

            return result;
        }catch(Throwable e){
            long costTime=System.currentTimeMillis()-startTime;
           log.error("【请求异常】方法名：{}，耗时：{}ms，异常：{}", methodName, costTime, e.getMessage());

            throw e;
        }
    }
}
