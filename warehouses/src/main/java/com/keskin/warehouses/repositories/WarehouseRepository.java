package com.keskin.warehouses.repositories;

import com.keskin.warehouses.entities.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
    boolean existsByNameAndIdNot(String name, Long id);

    boolean existsByName(String name);

    Optional<Warehouse> findByName(String name);
}