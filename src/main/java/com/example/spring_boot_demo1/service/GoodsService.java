package com.example.spring_boot_demo1.service;

import com.example.spring_boot_demo1.pojo.Goods;
import  com.github.pagehelper.PageInfo;

import  java.util.List;

public interface GoodsService {
    Integer deductstock(Integer id,Integer count);

    List<Goods> list();

    Goods getById(Integer id);

    PageInfo<Goods> page(int pageNum,int pageSize);

    Integer add(Goods goods);

    Integer delete(Integer id);

    Integer update(Goods goods);

    List<Goods> listWithCategory();

    List<Goods> listWithAll();

    List<Goods> selectByCategoryId(Integer categoryId);

    List<Goods> selectByName(String keyword);

    String generateCopy(Integer id);
}
