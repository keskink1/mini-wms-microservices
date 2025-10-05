CREATE DATABASE IF NOT EXISTS warehousesdb;

USE warehousesdb;

CREATE TABLE IF NOT EXISTS warehouses (
                                          id BIGINT NOT NULL AUTO_INCREMENT,
                                          name VARCHAR(255) NOT NULL UNIQUE,
    location VARCHAR(255) NOT NULL,
    capacity INT,
    PRIMARY KEY (id)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS warehouse_product_ids (
                                                     warehouse_id BIGINT NOT NULL,
                                                     product_id BIGINT NOT NULL,
                                                     PRIMARY KEY (warehouse_id, product_id),
    CONSTRAINT fk_warehouse
    FOREIGN KEY (warehouse_id)
    REFERENCES warehouses(id)
    ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
