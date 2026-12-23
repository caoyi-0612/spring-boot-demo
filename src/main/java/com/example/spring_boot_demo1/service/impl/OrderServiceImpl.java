package com.example.spring_boot_demo1.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.spring_boot_demo1.common.ResultCode;
import com.example.spring_boot_demo1.exception.BizException;
import com.example.spring_boot_demo1.mapper.GoodsMapper;
import com.example.spring_boot_demo1.mapper.OrderMapper;
import com.example.spring_boot_demo1.service.OrderService;

import java.math.BigDecimal;
import java.util.List;

import com.example.spring_boot_demo1.pojo.Goods;
import com.example.spring_boot_demo1.pojo.Order;

@Service 
public class OrderServiceImpl implements OrderService{
    
    @Autowired 
    private OrderMapper orderMapper;

    @Autowired
    private GoodsMapper goodsMapper;

    @Override 
    public List<Order> listOrder(){
        return orderMapper.selectOrder();
    }

    @Override
    public List<Order> selectByBuyerName(String buyerName){
        return orderMapper.selectByBuyerName(buyerName);
    }

    @Override
    @Transactional
    public Integer createOrder(Order order){
        Goods goods = goodsMapper.selectById(order.getGoodsId());
        if(goods==null){
            throw new BizException(ResultCode.NOT_FOUND);
        }
        if(goods.getStock()<order.getCount()){
            throw new BizException(ResultCode.STOCK_NOT_ENOUGH);
        }

        int s=goodsMapper.deductStock(order.getGoodsId(),order.getCount());
        if(s==0){
            throw new BizException(ResultCode.STOCK_NOT_ENOUGH);
        }
        order.setTotalPrice(goods.getPrice().multiply(BigDecimal.valueOf(order.getCount())));
        orderMapper.insert(order);

        return  order.getOrderId();
    }

    @Override
    @Transactional
    public Integer cancelOrder(Integer orderId){
        Order order = orderMapper.selectById(orderId);
        if(order==null){
            throw new BizException(ResultCode.NOT_FOUND);
        }

        int rows = orderMapper.cancelOrder(orderId);
        if(rows == 0){
            throw new BizException(ResultCode.ORDER_CANCELLED);
        }

        goodsMapper.restoreStock(order.getGoodsId(), order.getCount());
        return orderId;
    }

    @Override
    public List<Order> listByStatus(Integer status){
        if(status != null && status != 0 && status != 1){
            throw new BizException(ResultCode.PARAM_ERROR);
        }
        return orderMapper.selectByStatus(status);
    }
}
