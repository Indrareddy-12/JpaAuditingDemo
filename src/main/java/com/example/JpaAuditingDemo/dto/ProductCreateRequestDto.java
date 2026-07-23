package com.example.JpaAuditingDemo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class ProductCreateRequestDto {
    private String productName;
    private double price;
    private String category;
}
