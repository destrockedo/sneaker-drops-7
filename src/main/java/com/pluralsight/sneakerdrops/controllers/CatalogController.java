package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Catalog;
import com.pluralsight.sneakerdrops.service.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/catalog")
public class CatalogController {

    private CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public Catalog getCatalog() {
        return catalogService.getCatalog();
    }
}