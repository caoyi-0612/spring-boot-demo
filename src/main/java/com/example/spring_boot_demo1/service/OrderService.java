package com.example.spring_boot_demo1.service;

import java.util.List;

import com.example.spring_boot_demo1.pojo.Order;

public interface OrderService {
    List<Order> listOrder();

    List<Order> selectByBuyerName(String buyerName);

    Integer createOrder(Order order);

    Integer cancelOrder(Integer orderId);

    List<Order> listByStatus(Integer status);
    
}
