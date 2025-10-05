CREATE DATABASE IF NOT EXISTS productsdb;

USE productsdb;

CREATE TABLE IF NOT EXISTS products (
                                        id BIGINT NOT NULL AUTO_INCREMENT,
                                        name VARCHAR(255) NOT NULL UNIQUE,
    description TEXT,
    price DECIMAL(19,2) NOT NULL,
    stock_quantity INT NOT NULL,
    discount_percent INT,
    PRIMARY KEY (id)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
