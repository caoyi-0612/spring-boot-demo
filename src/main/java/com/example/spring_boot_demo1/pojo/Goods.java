package com.example.spring_boot_demo1.pojo;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Goods {
    private Integer id;

    @NotBlank (message="商品名称不能为空")
    private String name;

    @NotNull (message="库存不能为空")
    @Min (value=0,message = "库存不能为负数")
    private Integer stock;

    @NotNull (message = "价格不能为空")
    @DecimalMin(value = "0.00",message = "价格不能为负数")
    private BigDecimal price;

    @Min (value=0,message = "商品分类Id不能为负数")
    private Integer categoryId;
    private String categoryName;
    private Integer sellerId;
    private String sellerName;

    // 无参构造
    public Goods() {}

    // getter和setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public Integer getCategoryId(){return categoryId;}
    public void setCategoryId(Integer categoryId){this.categoryId=categoryId;}
    public String getCategoryName(){return categoryName;}
    public void setCategoryName(String categoryName){this.categoryName=categoryName;}
    public Integer getSellerId(){return sellerId;}
    public void setSellerId(Integer sellerId){this.sellerId=sellerId;}
    public String getSellerName(){return sellerName;}
    public void setSellerName(String sellerName){this.sellerName=sellerName;}
    public BigDecimal getPrice(){return price;}
    public void setPrice(BigDecimal price){this.price=price;}
}
