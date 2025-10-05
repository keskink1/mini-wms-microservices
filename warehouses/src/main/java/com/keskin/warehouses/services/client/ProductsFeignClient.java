package com.keskin.warehouses.services.client;


import com.keskin.warehouses.dto.product.ProductDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@FeignClient("products") // use the same name that was registered to eureka server
public interface ProductsFeignClient {


    @GetMapping("/api/product/fetchAll")
    public ResponseEntity<List<ProductDto>> fetchAllProducts();

    @GetMapping("/api/product/fetch")
    public ResponseEntity<ProductDto> getProduct(@RequestParam Long id);

    @PostMapping("/api/product/fetchByIds")
    public ResponseEntity<List<ProductDto>> fetchProductsByIds(@RequestBody List<Long> productIds);
}


