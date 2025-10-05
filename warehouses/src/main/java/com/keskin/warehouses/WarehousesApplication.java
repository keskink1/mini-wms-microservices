package com.keskin.warehouses;

import com.keskin.warehouses.dto.WarehousePropertiesDto;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableConfigurationProperties(WarehousePropertiesDto.class)
@EnableFeignClients
public class WarehousesApplication {

	public static void main(String[] args) {
		SpringApplication.run(WarehousesApplication.class, args);
	}

}
