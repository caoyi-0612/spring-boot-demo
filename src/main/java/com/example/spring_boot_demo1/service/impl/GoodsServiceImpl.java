package com.example.spring_boot_demo1.service.impl;

import com.example.spring_boot_demo1.common.ResultCode;
import com.example.spring_boot_demo1.exception.BizException;
import com.example.spring_boot_demo1.mapper.GoodsMapper;
import com.example.spring_boot_demo1.pojo.Goods;
import com.example.spring_boot_demo1.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service 
public class GoodsServiceImpl implements GoodsService{

    @Autowired 
    private GoodsMapper goodsMapper;

    @Override 
    @Transactional 
    public Integer deductstock(Integer id,Integer count){
        Goods goods=goodsMapper.selectById(id);
        if(goods==null){
            throw new BizException(ResultCode.NOT_FOUND);
        }
        if(goods.getStock()<count){
            throw new BizException(ResultCode.STOCK_NOT_ENOUGH);
        }
        goodsMapper.deductStock(id, count);
        return goods.getStock()-count;
    }
}
