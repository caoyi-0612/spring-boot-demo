package com.example.spring_boot_demo1.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.spring_boot_demo1.mapper.OrderMapper;
import com.example.spring_boot_demo1.service.OrderService;
import java.util.List;
import com.example.spring_boot_demo1.pojo.Order;

@Service 
public class OrderServiceImpl implements OrderService{
    
    @Autowired 
    private OrderMapper orderMapper;

    @Override 
    public List<Order> listOrder(){
        return orderMapper.selectOrder();
    }

    @Override
    public List<Order> selectByBuyerName(String buyerName){
        return orderMapper.selectByBuyerName(buyerName);
    }
}
