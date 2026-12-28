package com.example.spring_boot_demo1.controller;


import com.example.spring_boot_demo1.pojo.Goods;
import com.github.pagehelper.PageInfo;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.spring_boot_demo1.common.Result;

import com.example.spring_boot_demo1.service.GoodsService;
import org.springframework.web.bind.annotation.RequestParam;






@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Autowired 
    private GoodsService goodsService;


    // 查询全部商品：GET /goods/list
    @GetMapping("/list")
    public Result<List<Goods>> list() {
        return Result.success(goodsService.list());
    }

    // 按id查询商品：GET /goods/1
    @GetMapping("/{id}")
    public Result<Goods> getById(@PathVariable Integer id) {
        return Result.success(goodsService.getById(id));
    }

    // 扣库存：POST /goods/deduct?id=1&count=3
    @GetMapping("/deduct")
    public Result<Integer> deductStock(Integer id,Integer count){
        return Result.success(goodsService.deductstock(id, count));
    }

    @GetMapping("/add")
    public Result<Integer> addGoods(@Valid Goods goods) {
        return Result.success(goodsService.add(goods));
    }

    @GetMapping("/delete")
    public Result<Integer> deleteGoods(Integer id) {
        return Result.success(goodsService.delete(id));
    }

    @GetMapping("/update")
    public Result<Integer> update(@Valid Goods goods) {
        return Result.success(goodsService.update(goods));
    }

    @GetMapping("/page")
    public Result<PageInfo<Goods>> getByPage(int pageNum,int pageSize) {
        return Result.success(goodsService.page(pageNum, pageSize));
    }
    
    @GetMapping("/list-with-category")
    public Result<List<Goods>> listWithCategory() {
        return Result.success(goodsService.listWithCategory());
    }

    @GetMapping("/list-with-all")
    public Result<List<Goods>> listWithAll() {
        return Result.success(goodsService.listWithAll());
    }
    
    @GetMapping("/by-category")
    public Result<List<Goods>> selectByCategoryId(Integer categoryId) {
        return Result.success(goodsService.selectByCategoryId(categoryId));
    }

    @GetMapping("/like")
    public Result<List<Goods>> selectByName(String keyword) {
        return Result.success(goodsService.selectByName(keyword));
    }
    
    @GetMapping("/{id}/copy")
    public Result<String> generateCopy(@PathVariable Integer id) {
        return Result.success(goodsService.generateCopy(id));
    }
    
}
