package com.example.ecom.demoecoms.productmodule.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.ecom.demoecoms.productmodule.dto.ProductDto;
import com.example.ecom.demoecoms.productmodule.entity.Productentity;
import com.example.ecom.demoecoms.productmodule.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Page<ProductDto> getProducts(
            String search,
            String category,
            String status,
            int page,
            int size
    ) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Productentity> products = repo.findProducts(
                search,
                category,
                status,
                pageable
        );


        return products.map(p ->
                new ProductDto(
                        p.getId(),
                        p.getName(),
                        p.getCategory(),
                        p.getPrice(),
                        p.getStatus()
                )
        );

    }
}
