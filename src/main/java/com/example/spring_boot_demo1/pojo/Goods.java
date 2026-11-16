package com.example.spring_boot_demo1.pojo;

public class Goods {
    private Integer id;
    private String name;
    private Integer stock;

    // 无参构造
    public Goods() {}

    // getter和setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
