package com.example.product.Models.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "sku")
    private String sku;
    @Column(name = "import_price")
    private BigDecimal importPrice;
    @Column(name = "sell_price")
    private BigDecimal sellPrice;
    @Column(name = "stock_quantity")
    private Integer stockQuantity;
}
