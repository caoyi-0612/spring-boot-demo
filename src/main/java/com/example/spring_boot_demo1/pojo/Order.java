package com.example.spring_boot_demo1.pojo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public class Order {
    private Integer orderId;
    private Integer goodsId;

    @NotBlank(message = "购买人名字不能为空")
    private String buyerName;
    private Integer count;
    private BigDecimal totalPrice;
    private LocalDateTime createTime;
    private String goodsName;
    private String categoryName;

    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }
    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }
    public Integer getGoodsId() { return goodsId; }
    public void setGoodsId(Integer goodsId) { this.goodsId = goodsId; }
    public Integer getCount(){return count;}
    public void setCount(Integer count){this.count=count;}
    public BigDecimal getTotalPrice(){return totalPrice;}
    public void setTotalPrice(BigDecimal totalPrice){this.totalPrice=totalPrice;}
    public LocalDateTime getCreateTime(){return createTime;}
    public void setCreateTime(LocalDateTime createTime){this.createTime=createTime;}
    public String getGoodsName(){return goodsName;}
    public void setGoodsName(String goodsName){this.goodsName=goodsName;}
    public String getCategoryName(){return categoryName;}
    public void setCategoryName(String categoryName){this.categoryName=categoryName;}
}
