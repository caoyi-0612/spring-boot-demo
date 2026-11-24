package com.example.spring_boot_demo1.service.impl;

import com.example.spring_boot_demo1.common.ResultCode;
import com.example.spring_boot_demo1.exception.BizException;
import com.example.spring_boot_demo1.mapper.GoodsMapper;
import com.example.spring_boot_demo1.pojo.Goods;
import com.example.spring_boot_demo1.service.GoodsService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import java.util.List;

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

    @Override 
    public List<Goods> list(){
        return goodsMapper.selectAll();
    }

    @Override 
    public Goods getById(Integer id){
        Goods goods=goodsMapper.selectById(id);
        if(goods==null){
            throw new BizException(ResultCode.NOT_FOUND);
        }
        return  goods;
    }

    @Override 
    public PageInfo<Goods> page(int pageNum,int pageSize){
        PageHelper.startPage(pageNum,pageSize);
        List<Goods> list=goodsMapper.selectAll();
        return new PageInfo<>(list);
    }

    @Override 
    public Integer add(Goods goods){
        goodsMapper.insert(goods);
        return  goods.getId();
    }

    @Override 
    @Transactional 
    public Integer delete(Integer id){
        int rows=goodsMapper.deleteById(id);
        if(rows==0){
            throw new BizException(ResultCode.NOT_FOUND);
        }
        return rows;
    }

    @Override 
    @Transactional 
    public  Integer update(Goods goods){
        int rows=goodsMapper.update(goods);
        if(rows==0){
            throw new BizException(ResultCode.NOT_FOUND);
        }
        return rows;
    }

    @Override 
    public List<Goods> listWithCategory(){
        return goodsMapper.selectAllWithCategory();
    }

    @Override 
    public  List<Goods> listWithAll(){
        return goodsMapper.selectAllWithAll();
    }
}
