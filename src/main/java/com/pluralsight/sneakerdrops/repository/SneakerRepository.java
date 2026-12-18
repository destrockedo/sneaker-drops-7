package com.pluralsight.sneakerdrops.repository;

import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface SneakerRepository extends JpaRepository<Sneaker, Integer> {

    // Finds all sneakers matching the given brand
    List<Sneaker> findByBrand(String brand);

    // Finds all sneakers below the given price
    List<Sneaker> findByPriceLessThan(BigDecimal price);

    // Finds all sneakers at or below the given price
    List<Sneaker> findByPriceLessThanEqual(BigDecimal price);

    // Finds all sneakers above the given price
    List<Sneaker> findByPriceGreaterThan(BigDecimal price);

    // Finds all sneakers within a price range (including min and max)
    List<Sneaker> findByPriceBetween(BigDecimal min, BigDecimal max);

    // Finds sneakers that contain the given text in their model name
    List<Sneaker> findByModelContaining(String model);

    // Finds all limited edition sneakers
    List<Sneaker> findByLimitedEditionTrue();

    // Finds sneakers matching BOTH conditions
    List<Sneaker> findByBrandAndLimitedEdition(String brand, boolean limitedEdition);

    // Finds sneakers matching EITHER condition
    List<Sneaker> findByBrandOrReleaseYear(String brand, int releaseYear);

    // Finds sneakers by brand and sorts them from lowest to highest price
    List<Sneaker> findByBrandOrderByPriceAsc(String brand);

    // Checks if a sneaker with this brand and model already exists
    boolean existsByBrandAndModel(String brand, String model);

    // Counts how many sneakers belong to a brand
    long countByBrand(String brand);

    // Spring Data JPA automatically generates queries
    // based on the method names and entity field names.
    // No manual SQL or method body is required.
}