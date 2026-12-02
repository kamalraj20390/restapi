package com.adda.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adda.app.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
