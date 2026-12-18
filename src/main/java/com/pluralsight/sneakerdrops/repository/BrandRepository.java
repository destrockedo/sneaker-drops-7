package com.pluralsight.sneakerdrops.repository;

import com.pluralsight.sneakerdrops.models.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrandRepository extends JpaRepository<Brand, Integer> {
}