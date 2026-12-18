package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SneakerService {

    private SneakerRepository sneakerRepository;

    public List<Sneaker> search(String brand, BigDecimal minPrice,
                                BigDecimal maxPrice, Boolean limited) {

        // Retrieves all sneakers from the database
        List<Sneaker> sneakers = sneakerRepository.findAll();

        // If no brand, get every sneaker
        if (brand == null) {
            sneakers = sneakerRepository.findAll();
        } else {
            // else, get sneakers matching the brand
            sneakers = sneakerRepository.findByBrand(brand);
        }

        return sneakers.stream()

                // Filters by brand, or skips if brand is null
                //.filter(sneaker -> brand == null || sneaker.getBrand().equalsIgnoreCase(brand))

                // Keeps sneakers at or above the minimum price
                .filter(sneaker -> minPrice == null || sneaker.getPrice().compareTo(minPrice) >= 0)

                // Keeps sneakers at or below the maximum price
                .filter(sneaker -> maxPrice == null || sneaker.getPrice().compareTo(maxPrice) <= 0)

                // Filters by limited edition status
                .filter(sneaker -> limited == null || sneaker.isLimitedEdition() == limited)

                // Converts the filtered stream back into a list
                .collect(Collectors.toList());
    }

    public SneakerService(SneakerRepository sneakerRepository) {
        this.sneakerRepository = sneakerRepository;
    }

    public List<Sneaker> getAll() {
        return sneakerRepository.findAll();
    }

    public Sneaker getById(int id) {
        return sneakerRepository.findById(id).orElse(null);
    }

    public Sneaker create(Sneaker sneaker) {
        // Checks whether the brand and model already exist
        if (sneakerRepository.existsByBrandAndModel(
                sneaker.getBrand(), sneaker.getModel())) {

            // Returns null instead of saving a dup
            return null;
        }
       sneaker.setSneakerId(0);
        return sneakerRepository.save(sneaker);
    }

    public Sneaker update(int id, Sneaker sneaker) {

        Sneaker existingSneaker = getById(id);

        if (existingSneaker == null) {
            return null;
        }

        existingSneaker.setBrand(sneaker.getBrand());
        existingSneaker.setModel(sneaker.getModel());
        existingSneaker.setPrice(sneaker.getPrice());
        existingSneaker.setReleaseYear(sneaker.getReleaseYear());
        existingSneaker.setLimitedEdition(sneaker.isLimitedEdition());

        return sneakerRepository.save(existingSneaker);
    }

    public boolean delete(int id) {

        if (!sneakerRepository.existsById(id)) {
            return false;
        }

        sneakerRepository.deleteById(id);
        return true;
    }
}