package com.example.JpaAuditingDemo.repository;

import com.example.JpaAuditingDemo.entity.ProductsInformation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository  extends JpaRepository<ProductsInformation,Integer> {
}
