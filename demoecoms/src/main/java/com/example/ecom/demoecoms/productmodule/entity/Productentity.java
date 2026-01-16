package com.example.ecom.demoecoms.productmodule.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Productentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String category;   // ✅ ADD THIS

    private double price;

    private String status;

    // getters & setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getStatus() { return status; }
}

