package com.keskin.warehouses.dto.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDto {

    @JsonIgnore
    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private int stockQuantity;

    private int discountPercent;
}
