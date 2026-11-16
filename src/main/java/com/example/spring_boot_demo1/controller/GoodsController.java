package com.example.spring_boot_demo1.controller;

import com.example.spring_boot_demo1.mapper.GoodsMapper;
import com.example.spring_boot_demo1.pojo.Goods;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/goods")
public class GoodsController {

    // 自动注入Mapper：Spring帮你把实例送过来，不用自己new、自己开session
    @Autowired
    private GoodsMapper goodsMapper;

    // 查询全部商品：GET /goods/list
    @GetMapping("/list")
    public List<Goods> list() {
        return goodsMapper.selectAll();
    }

    // 按id查询商品：GET /goods/1
    @GetMapping("/{id}")
    public Goods getById(@PathVariable Integer id) {
        return goodsMapper.selectById(id);
    }

    // 扣库存：POST /goods/deduct?id=1&count=3
    @GetMapping("/deduct")
    @Transactional // 注解事务：方法里所有SQL要么全成，要么全回滚
    public String deductStock(Integer id, Integer count) {
        Goods goods = goodsMapper.selectById(id);
        if (goods == null) {
            return "商品不存在";
        }
        if (goods.getStock() < count) {
            return "库存不足，当前库存：" + goods.getStock();
        }
        goodsMapper.deductStock(id, count);
        return "扣减成功，剩余库存：" + (goods.getStock() - count);
    }

    @GetMapping("/add")
    public String addGoods(Goods goods) {
        int rows=goodsMapper.insert(goods);
        return rows>0?"新增成功，商品id："+goods.getId():"新增失败";
    }

    @GetMapping("/delete")
    public String deleteGoods(Integer id) {
        int rows=goodsMapper.deleteById(id);
        return rows>0?"删除成功":"删除失败，商品不存在";
    }

    @GetMapping("/update")
    public String update(Goods goods) {
        int result = goodsMapper.update(goods);
        if(result > 0){
            return  "修改成功";
        }else{
            return "修改失败，商品不存在";
        }
    }

    @GetMapping("/page")
    public PageInfo<Goods> getByPage(int pageNum,int pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<Goods> list = goodsMapper.selectAll();
        return new PageInfo<>(list);
    }
    
    
}
