/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author Gayathri Nayananjali
 */
public class Product implements Serializable {

    private int productID;
    private String productName;
    private String category;
    private String brand;
    private double price;
    private int stockQantity;

    public Product(int productID, String productName, String category, String brand, double price, int stockQantity) {
        this.productID = productID;
        this.productName = productName;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.stockQantity = stockQantity;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStockQantity() {
        return stockQantity;
    }

    public void setStockQantity(int stockQantity) {
        this.stockQantity = stockQantity;
    }

}
