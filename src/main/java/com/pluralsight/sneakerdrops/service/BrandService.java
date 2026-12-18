package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.repository.BrandRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandService {

    private BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public List<Brand> getAll() {
        return brandRepository.findAll();
    }
}