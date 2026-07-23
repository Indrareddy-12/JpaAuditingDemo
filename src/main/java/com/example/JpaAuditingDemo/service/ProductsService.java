package com.example.JpaAuditingDemo.service;

import com.example.JpaAuditingDemo.dto.ProductCreateRequestDto;
import com.example.JpaAuditingDemo.entity.ProductsInformation;
import com.example.JpaAuditingDemo.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProductsService {

    private final ProductRepository productRepository;

    public String addProduct(ProductCreateRequestDto productCreateRequestDto){
        ProductsInformation product = ProductsInformation.builder()
                .productName(productCreateRequestDto.getProductName())
                .price(productCreateRequestDto.getPrice())
                .category(productCreateRequestDto.getCategory())
                .build();

        ProductsInformation savedProduct = productRepository.save(product);
        return "Product with Id :"+savedProduct.getProductId()+" added to DB";
    }

    public String updateProduct(int id,double price){
        ProductsInformation productToUpdate = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found with the Id :" + id));
        productToUpdate.setPrice(price);
        return "Product with Id :"+productToUpdate.getProductId()+" is updated";

    }
}
