package com.example.demo.errorcom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/pavan")
public class ProductController {
	@Autowired
	private  ProductService productservices;
	
	@GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productservices.getProductById(id);
    }
}
