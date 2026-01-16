package com.example.ecom.demoecoms.productmodule.dto;
public record ProductDto(
        Long id,
        String name,
        String category,
        Double price,
        String status
) {}

