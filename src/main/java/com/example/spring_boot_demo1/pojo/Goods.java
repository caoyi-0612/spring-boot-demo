package com.example.spring_boot_demo1.pojo;

public class Goods {
    private Integer id;
    private String name;
    private Integer stock;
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
}
