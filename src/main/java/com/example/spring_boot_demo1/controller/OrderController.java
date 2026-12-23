package com.example.spring_boot_demo1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_boot_demo1.common.Result;
import com.example.spring_boot_demo1.service.OrderService;

import jakarta.validation.Valid;

import com.example.spring_boot_demo1.pojo.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("/orders")
public class OrderController {
    
    @Autowired 
    private OrderService orderService;

    @GetMapping("/list-with-goods")
    public Result<List<Order>> listOrder(){
        return Result.success(orderService.listOrder());
    }

    @GetMapping("/select-buyer-name")
    public Result<List<Order>> selectByBuyerName(@Valid String buyerName) {
        return Result.success(orderService.selectByBuyerName(buyerName));
    }

    @PostMapping("/create")
    public Result<Integer> createOrder(@Valid Order order) {
        return Result.success(orderService.createOrder(order));
    }
    
    @PostMapping("/{id}/cancel")
    public Result<Integer> cancelOrder(@PathVariable Integer id) {
        return Result.success(orderService.cancelOrder(id));
    }
    
    @GetMapping("/list-by-status")
    public Result<List<Order>> listByStatus(@RequestParam(required = false) Integer status) {
        return Result.success(orderService.listByStatus(status));
    }
    
}
