package com.keskin.products.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "products")
@Getter
@Setter
public class ProductPropertiesDto {
    private String version;
    private String message;
    private Map<String, String> contactDetails;
}
