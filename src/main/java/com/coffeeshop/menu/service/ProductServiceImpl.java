package com.coffeeshop.menu.service;

import java.util.List;
import java.util.Optional;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coffeeshop.menu.exceptions.ResourceNotFoundException;
import com.coffeeshop.menu.model.Product;
import com.coffeeshop.menu.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
	// @Autowired
	// private ProductRepository productRepository;
	private final ProductRepository productRepository;

	//@Autowired
	public ProductServiceImpl(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	@Override
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	@Override
	public Product addProduct(Product product) {
    return this.productRepository.save(product); // On retourne le produit sauvegardé
}
	@Override
	public Product getProductById(int id) {
		Optional<Product> optional=productRepository.findById(id);
		Product product=null;
		if (optional.isPresent()) {
			product = optional.get();}
		else {
			throw new ResourceNotFoundException("Product not found for id:"+id);
		}
		return product;
	}
	@Override
	public void deleteProductById(int id) {
		this.productRepository.deleteById(id);
	}
	@Override
	public Product updateProduct(Product product) {
		return this.productRepository.save(product);
	}
	
}
