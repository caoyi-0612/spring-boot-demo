package com.example.spring_boot_demo1.mapper;

import java.util.List;
import com.example.spring_boot_demo1.pojo.Order;

import io.lettuce.core.dynamic.annotation.Param;

import org.apache.ibatis.annotations.Mapper;

@Mapper 
public interface OrderMapper {
    List<Order> selectOrder();

    List<Order> selectByBuyerName(String buyerName);

    int insert(Order order);

    Order selectById(Integer orderId);

    int cancelOrder(Integer orderId);

    List<Order> selectByStatus(@Param("status") Integer status);
}
