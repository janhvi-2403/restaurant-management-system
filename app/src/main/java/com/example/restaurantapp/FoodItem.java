package com.example.restaurantapp;

public class FoodItem {
    private int imageResId;
    private String name;
    private String price;
    private String discount;

    public FoodItem(int imageResId, String name, String price, String discount) {
        this.imageResId = imageResId;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getDiscount() {
        return discount;
    }
}
