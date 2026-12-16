package com.mobappdev.finalexam;

public class ProductModel {
    private String productId;
    private String productName;
    private String productType;
    private double price;

    public ProductModel() {}

    public ProductModel(String productId, String productName, String productType, double price) {
        this.productId = productId;
        this.productName = productName;
        this.productType = productType;
        this.price = price;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}