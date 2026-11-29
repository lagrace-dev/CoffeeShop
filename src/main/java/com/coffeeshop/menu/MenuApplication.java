package com.coffeeshop.menu;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.coffeeshop.menu.model.Product;
import com.coffeeshop.menu.service.ProductService;

@SpringBootApplication
public class MenuApplication {

	public static void main(String[] args) {
		SpringApplication.run(MenuApplication.class, args);
		
	}
	@Bean
CommandLineRunner seedProducts(ProductService productService) {
    return args -> {
        if (productService.getAllProducts().isEmpty()) {
            productService.addProduct(new Product(0, "Espresso", 2.50, "https://example.com/images/espresso.jpg"));
            productService.addProduct(new Product(0, "Latte", 3.50, "https://example.com/images/latte.jpg"));
            productService.addProduct(new Product(0, "Croissant", 2.00, "https://example.com/images/croissant.jpg"));
            productService.addProduct(new Product(0, "Chocolate Muffin", 2.25, "https://example.com/images/chocolate-muffin.jpg"));
            productService.addProduct(new Product(0, "Americano", 2.75, "https://example.com/images/americano.jpg"));
        }
    };
}

}
