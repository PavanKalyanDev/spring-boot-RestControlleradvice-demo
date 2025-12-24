package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
	private Long productId;   // camelCase (Java standard)
    private String productName;
    private double price;

}
