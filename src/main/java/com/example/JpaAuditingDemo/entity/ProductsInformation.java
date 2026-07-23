package com.example.JpaAuditingDemo.entity;

import com.example.JpaAuditingDemo.audit.Auditable;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ProductsInformation extends Auditable<String> {

    @Id
    @SequenceGenerator(name = "info_seq",sequenceName = "info_seq")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "info_seq")
    private int productId;
    private String productName;
    private double price;
    private String category;



}
