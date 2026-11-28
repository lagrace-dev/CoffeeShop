package com.coffeeshop.menu.service;

import java.util.List;

import com.coffeeshop.menu.model.Product;


public interface ProductService {
	List<Product> getAllProducts();
	Product addProduct(Product product);
	Product getProductById(int id);
	void deleteProductById(int id);
	Product updateProduct(Product product);
	}
