package com.bickynani.colorshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "color_products")
public class ColorProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String code;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String shade;
    @Column(nullable = false)
    private String hexCode;
    @Column(nullable = false)
    private Integer price;
    @Column(length = 800)
    private String description;
    private String imagePath;

    public ColorProduct() {}
    public ColorProduct(String code, String name, String shade, String hexCode, Integer price, String description, String imagePath) {
        this.code = code; this.name = name; this.shade = shade; this.hexCode = hexCode;
        this.price = price; this.description = description; this.imagePath = imagePath;
    }
    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getShade() { return shade; }
    public String getHexCode() { return hexCode; }
    public Integer getPrice() { return price; }
    public String getDescription() { return description; }
    public String getImagePath() { return imagePath; }
}
