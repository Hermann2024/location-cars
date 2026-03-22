package com.locauto.catalog.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
public class VehicleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String code;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String category;
    @Column(nullable = false)
    private String tagline;
    @Column(nullable = false)
    private String city;
    @Column(nullable = false)
    private BigDecimal pricePerDay;
    @Column(nullable = false)
    private double rating;
    @Column(nullable = false)
    private boolean featured;
    @Column(nullable = false, length = 1000)
    private String image;
    @Column(nullable = false, length = 2000)
    private String features;

    public VehicleEntity() {
    }

    public VehicleEntity(Long id, String code, String name, String category, String tagline, String city, BigDecimal pricePerDay, double rating, boolean featured, String image, String features) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.category = category;
        this.tagline = tagline;
        this.city = city;
        this.pricePerDay = pricePerDay;
        this.rating = rating;
        this.featured = featured;
        this.image = image;
        this.features = features;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getTagline() { return tagline; }
    public String getCity() { return city; }
    public BigDecimal getPricePerDay() { return pricePerDay; }
    public double getRating() { return rating; }
    public boolean isFeatured() { return featured; }
    public String getImage() { return image; }
    public String getFeatures() { return features; }
}
