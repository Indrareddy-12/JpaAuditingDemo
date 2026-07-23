package com.example.JpaAuditingDemo.controller;

import com.example.JpaAuditingDemo.dto.ProductCreateRequestDto;
import com.example.JpaAuditingDemo.service.ProductsService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/product")
public class ProductsController {

    private ProductsService productsService;

    @PostMapping("/addProduct")
    public ResponseEntity<String> addProduct(@RequestBody ProductCreateRequestDto productCreateRequestDto){
        return new ResponseEntity<>(productsService.addProduct(productCreateRequestDto), HttpStatus.OK);
    }
    @PutMapping("/updateProduct/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestParam("price") double price){
        return new ResponseEntity<>(productsService.updateProduct(id,price),HttpStatus.OK);
    }
}
