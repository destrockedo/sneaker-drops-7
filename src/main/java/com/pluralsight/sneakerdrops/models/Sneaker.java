package com.pluralsight.sneakerdrops.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Entity
@Table(name = "sneakers")
public class Sneaker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sneaker_id")
    private int sneakerId;

    // NEW: Prevents missing or blank brands
    @NotBlank(message = "A brand is required")
    @Column(name = "brand")
    private String brand;

    // NEW: Prevents missing or blank models
    @NotBlank(message = "A model is required")
    @Column(name = "model")
    private String model;

    // NEW: Price must be provided and cannot be negative
    @NotNull(message = "A price is required")
    @Min(value = 0, message = "The price can not be negative")
    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "release_year")
    private int releaseYear;

    @Column(name = "limited_edition")
    private boolean limitedEdition;

    public Sneaker() {
    }

    public Sneaker(int sneakerId, String brand, String model,
                   BigDecimal price, int releaseYear, boolean limitedEdition) {

        this.sneakerId = sneakerId;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.releaseYear = releaseYear;
        this.limitedEdition = limitedEdition;
    }

    public int getSneakerId() {
        return sneakerId;
    }

    public void setSneakerId(int sneakerId) {
        this.sneakerId = sneakerId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public boolean isLimitedEdition() {
        return limitedEdition;
    }

    public void setLimitedEdition(boolean limitedEdition) {
        this.limitedEdition = limitedEdition;
    }
}