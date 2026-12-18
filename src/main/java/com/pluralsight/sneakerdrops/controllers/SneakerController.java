package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/sneakers")
@CrossOrigin
public class SneakerController {

    private SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    // RequestParam grabs information from the query string of the URL
    // required = false means the user does not have to provide the information
    // If information is not provided, the parameter becomes null

    @GetMapping
    public List<Sneaker> getAll(
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Boolean limited) {

        return sneakerService.search(brand, minPrice, maxPrice, limited);
    }

    /*@GetMapping
    public List<Sneaker> getAll() {
        return sneakerService.getAll();
    }*/

    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable int id) {

        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Sneaker id must be greater than zero"
            );
        }

        Sneaker sneaker = sneakerService.getById(id);

        if (sneaker == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }

        return sneaker;
    }

    // NEW: @Valid checks the validation rules in the Sneaker class
    // before allowing the method to run
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sneaker create(@Valid @RequestBody Sneaker sneaker) {

        // NEW: Checks the release year before creating the sneaker
        checkReleaseYear(sneaker);

        Sneaker createdSneaker = sneakerService.create(sneaker);

        // NEW: If the service returns null, the sneaker already exists
        // Returns 409 Conflict instead of creating a duplicate
        if (createdSneaker == null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Sneaker already exists"
            );
        }

        return createdSneaker;
    }

    @PutMapping("/{id}")
    public Sneaker update(@PathVariable int id, @Valid @RequestBody Sneaker sneaker) {

        // NEW: Checks the release year before updating the sneaker
        checkReleaseYear(sneaker);

        Sneaker updatedSneaker = sneakerService.update(id, sneaker);

        if (updatedSneaker == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }

        return updatedSneaker;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {

        if (!sneakerService.delete(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }
    }

    //Prevents sneakers from having a release year later than next year
    private void checkReleaseYear(Sneaker sneaker) {

        // Automatically retrieves the current year and adds one
        int nextYear = LocalDate.now().getYear() + 1;

        if (sneaker.getReleaseYear() > nextYear) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Release year cannot be later than next year"
            );
        }
    }
}