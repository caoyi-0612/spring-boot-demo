package com.example.spring_boot_demo1.mapper;

import com.example.spring_boot_demo1.pojo.Goods;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface GoodsMapper {
    List<Goods> selectAll();
    Goods selectById(Integer id);
    int deductStock(Integer id, Integer count);
    int insert(Goods goods);
    int deleteById(Integer id);
    int update(Goods goods);
    List<Goods> selectAllWithCategory();
    List<Goods> selectAllWithAll();
    List<Goods> selectByCategoryId(Integer categoryId);
    List<Goods> selectByName(String keyword);
    int restoreStock(Integer id,Integer count);
}
