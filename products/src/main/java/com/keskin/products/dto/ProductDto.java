package com.keskin.products.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDto {
    private String name;

    private String description;

    private BigDecimal price;

    private int stockQuantity;

    private int discountPercent;
}
