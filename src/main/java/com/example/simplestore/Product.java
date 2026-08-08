package com.example.simplestore;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;

    @Column(name = "image_url")
    private String imageUrl;

    public Product() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public Double getPrice() { return price; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}