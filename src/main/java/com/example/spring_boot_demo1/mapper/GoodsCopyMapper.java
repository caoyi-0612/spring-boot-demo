package com.example.spring_boot_demo1.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.spring_boot_demo1.pojo.GoodsCopy;

@Mapper
public interface GoodsCopyMapper {
    GoodsCopy selectByGoodsId(Integer goodsId);
    int insert(GoodsCopy copy);  
} 
