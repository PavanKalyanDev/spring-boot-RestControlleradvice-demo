package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.exceptionspractice.OrderNotFoundException;
import com.example.demo.model.Product;
@Service
public class ProductService {

	  private List<Product> productList = new ArrayList<>();

	    public ProductService() {
	        productList.add(new Product(1L, "Laptop", 50000));
	        productList.add(new Product(2L, "Mobile", 20000));
	    }

	    public Product getProductById(Long id) {

	        return productList.stream()
	                .filter(product -> product.getProductId().equals(id))
	                .findFirst()
	                .orElseThrow(() ->
	                        new OrderNotFoundException("Product id not found: " + id));
	    }
}