package com.pluralsight.sneakerdrops.models;

import jakarta.persistence.*;

@Entity
@Table(name = "brands")
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "brand_id")
    private int brandId;

    @Column(name = "name")
    private String name;

    @Embedded
    private Headquarters headquarters;

    public Brand() {
    }

    public Brand(int brandId, String name, Headquarters headquarters) {
        this.brandId = brandId;
        this.name = name;
        this.headquarters = headquarters;
    }

    public int getBrandId() {
        return brandId;
    }

    public void setBrandId(int brandId) {
        this.brandId = brandId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Headquarters getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Headquarters headquarters) {
        this.headquarters = headquarters;
    }
}