package com.transaction.demo_one.repository;

import com.transaction.demo_one.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
