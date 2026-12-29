package com.example.spring_boot_demo1.service.impl;

import com.example.spring_boot_demo1.common.ResultCode;
import com.example.spring_boot_demo1.exception.BizException;
import com.example.spring_boot_demo1.mapper.GoodsCopyMapper;
import com.example.spring_boot_demo1.mapper.GoodsMapper;
import com.example.spring_boot_demo1.pojo.Goods;
import com.example.spring_boot_demo1.pojo.GoodsCopy;
import com.example.spring_boot_demo1.service.AiService;
import com.example.spring_boot_demo1.service.GoodsService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service 
public class GoodsServiceImpl implements GoodsService{

    private static final Logger log = LoggerFactory.getLogger(GoodsServiceImpl.class);

    @Autowired 
    private GoodsMapper goodsMapper;

    @Autowired 
    private StringRedisTemplate redisTemplate;

    @Autowired 
    private ObjectMapper objectMapper;

    @Autowired
    private AiService aiService;

    @Autowired
    private GoodsCopyMapper goodsCopyMapper;

    @Override
    public String generateCopy(Integer id){
        GoodsCopy existing=goodsCopyMapper.selectByGoodsId(id);
        if(existing!=null){
            log.info("商品文案命中落库缓存,goodsId={}",id);
            return existing.getContent();
        }

        Goods goods = goodsMapper.selectById(id);
        if(goods==null){
            throw new BizException(ResultCode.NOT_FOUND);
        }

        String prompt = "请为下面的商品写一段不超过80字的营销文案，只输出文案："
                +"商品名："+goods.getName()
                +"，价格："+goods.getPrice()+"元"
                +"，库存："+goods.getStock()+"件。";

        String content = aiService.chat(prompt);

        GoodsCopy copy= new GoodsCopy();
        copy.setGoodsId(id);
        copy.setContent(content);
        goodsCopyMapper.insert(copy);

        return content;
    }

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
        int s=goodsMapper.deductStock(id, count);
        if (s==0) {
            throw new BizException(ResultCode.STOCK_NOT_ENOUGH);
        }
        return goods.getStock()-count;
    }

    @Override 
    public List<Goods> list(){
        return goodsMapper.selectAll();
    }

    @Override 
    public Goods getById(Integer id){
        String key="goods:"+id;

        String cached=redisTemplate.opsForValue().get(key);
        if(cached!=null){
            try{
                log.info("缓存命中,key={}",key);
                return objectMapper.readValue(cached,Goods.class);
            }catch(JsonProcessingException e){
                log.warn("缓存反序列化失败,降级查库,key={}",key,e);
            }
        }

        Goods goods=goodsMapper.selectById(id);
        if(goods==null){
            throw new BizException(ResultCode.NOT_FOUND);
        }

        try{
            redisTemplate.opsForValue()
                .set(key, objectMapper.writeValueAsString(goods),30,TimeUnit.MINUTES);
            log.info("回写缓存,key={}",key);
        }catch(JsonProcessingException e){
            log.warn("缓存序列化失败,跳过回写,key={}",key,e);
        }
        return  goods;
    }

    @Override
    public List<Goods> selectByName(String keyword){
        if(keyword==null||keyword.isBlank()){
            return new ArrayList<>();
        }

        String key="goods:search:"+keyword;

        String cached=redisTemplate.opsForValue().get(key);
        if(cached!=null){
            try{
                log.info("缓存命中,key={}",key);
                return objectMapper.readValue(cached,new TypeReference<List<Goods>>() {} );
            }catch(JsonProcessingException e){
                log.warn("缓存反序列化失败,降级查库,key={}",key,e);
            }
        }

        List<Goods> list=goodsMapper.selectByName(keyword);

        if(list.isEmpty()){
            try{
                redisTemplate.opsForValue()
                    .set(key,objectMapper.writeValueAsString(list),5,TimeUnit.MINUTES);
                log.info("回写缓存,key={}",key);
            }catch(JsonProcessingException e){
                log.warn("缓存序列化失败,跳过回写,key={}",key,e);
            }
            return list;
        }

        try{
            redisTemplate.opsForValue()
                .set(key,objectMapper.writeValueAsString(list),30,TimeUnit.MINUTES);
            log.info("回写缓存,key={}",key);
        }catch(JsonProcessingException e){
            log.warn("缓存序列化失败,跳过回写,key={}",key,e);
        }
        return list;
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

    @Override
    public  List<Goods> selectByCategoryId(Integer categoryId){
        return goodsMapper.selectByCategoryId(categoryId);
    }
}
