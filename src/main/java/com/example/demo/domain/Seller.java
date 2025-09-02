package com.example.demo.domain;

import org.springframework.stereotype.Component;

@Component
public class Seller {
    private String name = "Default Seller";
    private String store = "Default Store";
    private Product product;

    public Seller(String name, String store, Product product) {
        this.name = name;
        this.store = store;
        this.product = product;
    }

    public Seller(Product product) {
        this.product = product;
    }

    public Seller(String name, String store) {
        this.name = name;
        this.store = store;
    }
    public Seller() {
    }

    public void showSellerInfo() {
        System.out.println("Seller: " + name + ", Store: " + store);
        System.out.println("Product: " + product.getName() + ", Price: $" + product.getPrice());
    }
    public void showSellerInfo2() {
        System.out.println("Seller: " + name + ", Store: " + store);
    }
    public String showSellerInfo3() {
        return "Seller: " + name + ", Store: " + store;
    }

    public void setStore(String store) {
        this.store = store;
    }

    public void setName(String name) {
        this.name = name;
    }

}