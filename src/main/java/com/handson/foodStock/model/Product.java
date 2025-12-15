package com.handson.foodStock.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;


@Document(collection = "products")
public class Product {

    @Id
    private String id;
    private LocalDate expiryDate;   // כרגע רק תאריך
    private String imagePath;// אופציונלי
    private int quantity;
    private String name;
    private String imageKey;

    public Product(LocalDate expiryDate, String imagePath,int quantity, String name,String id, String imageKey  ) {
        this.expiryDate = expiryDate;
        this.imagePath = imagePath;
        this.id=id;
        this.quantity = quantity;
        this.name=name;
        this.imageKey=imageKey;

    }
    public Product(Product other) {
        this.id = other.id;
        this.name = other.name;
        this.quantity = other.quantity;
        this.expiryDate = other.expiryDate;
        this.imageKey = other.imageKey;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImageKey() {
        return imageKey;
    }

    public void setImageKey(String imageKey) {
        this.imageKey = imageKey;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Product() {

    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }


    public Product(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setExpirationDate(LocalDate expired) {
        this.expiryDate = expired;
    }
    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", expiryDate='" + expiryDate.toString() + '\'' +
                ", imagePath='" + imagePath + '\'' +
                '}';
    }
}
