package com.pluralsight.sneakerdrops.models;

import java.util.List;

public class Catalog {

    private List<Sneaker> sneakers;
    private List<Brand> brands;

    public Catalog(List<Sneaker> sneakers, List<Brand> brands) {
        this.sneakers = sneakers;
        this.brands = brands;
    }

    public List<Sneaker> getSneakers() {
        return sneakers;
    }

    public List<Brand> getBrands() {
        return brands;
    }
}