package com.example.ecom.demoecoms.productmodule.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import com.example.ecom.demoecoms.productmodule.dto.ProductDto;
import com.example.ecom.demoecoms.productmodule.service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public Page<ProductDto> getProducts(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size
    ) {
        return service.getProducts(search, category, status, page, size);
    }
}
