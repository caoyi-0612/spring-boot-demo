package com.example.spring_boot_demo1.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.spring_boot_demo1.pojo.AiCopyTask;

import io.lettuce.core.dynamic.annotation.Param;

@Mapper
public interface AiCopyTaskMapper {
    AiCopyTask selectById(Integer id);
    int insert(AiCopyTask task);
    int markSuccess(@Param("id") Integer id,@Param("result") String result);
    int markFail(@Param("id") Integer id,@Param("errorMsg") String errorMsg);
}
