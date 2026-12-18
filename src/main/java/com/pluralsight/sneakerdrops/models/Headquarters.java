package com.pluralsight.sneakerdrops.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Headquarters {

    @Column(name = "city")
    private String city;

    @Column(name = "country")
    private String country;

    public Headquarters() {
    }

    public Headquarters(String city, String country) {
        this.city = city;
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}