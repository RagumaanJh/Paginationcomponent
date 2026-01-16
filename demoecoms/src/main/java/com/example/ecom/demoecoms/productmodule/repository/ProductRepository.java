package com.example.ecom.demoecoms.productmodule.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.ecom.demoecoms.productmodule.entity.Productentity;

import org.springframework.data.domain.Pageable;


public interface ProductRepository extends JpaRepository<Productentity, Long> {

        @Query("""
        SELECT p FROM Productentity p
        WHERE (:search IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%')))
        AND (:category IS NULL OR p.category = :category)
        AND (:status IS NULL OR p.status = :status)
    """)
        Page<Productentity> findProducts(
                @Param("search") String search,
                @Param("category") String category,
                @Param("status") String status,
                Pageable pageable
        );



}
