package com.keskin.warehouses.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "warehouses")
@Getter
@Setter
public class WarehousePropertiesDto {
    private String version;
    private String message;
    private Map<String, String> contactDetails;
}
