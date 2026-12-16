package com.mobappdev.finalexam;

public class WishlistModel {
    private String wishlistId;
    private String userEmail;
    private String productId;
    private String productName;
    private String productType;
    private double price;

    public WishlistModel() {}

    public WishlistModel(String wishlistId, String userEmail, String productId, String productName, String productType, double price) {
        this.wishlistId = wishlistId;
        this.userEmail = userEmail;
        this.productId = productId;
        this.productName = productName;
        this.productType = productType;
        this.price = price;
    }

    public String getWishlistId() { return wishlistId; }
    public void setWishlistId(String wishlistId) { this.wishlistId = wishlistId; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}