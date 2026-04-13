package com.ss7bai1.model.dto;

import org.springframework.web.multipart.MultipartFile;

public class FoodDTO {
    private String name;
    private double price;
    private MultipartFile imagePath;

    public FoodDTO() {}

    public FoodDTO(String name, double price, MultipartFile imagePath) {
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public MultipartFile getImagePath() {
        return imagePath;
    }

    public void setImagePath(MultipartFile imagePath) {
        this.imagePath = imagePath;
    }
}