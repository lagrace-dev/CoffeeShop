package com.coffeeshop.menu;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.coffeeshop.menu.model.Product;
import com.coffeeshop.menu.repository.UserRepository;
import com.coffeeshop.menu.service.ProductService;
import com.coffeeshop.menu.model.User;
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
@Bean
CommandLineRunner seedAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    return args -> {
        String adminUsername = "admin";
        if (userRepository.findByUsername(adminUsername)==null) {
            User admin = new User();
            admin.setUsername(adminUsername);
            admin.setPassword(passwordEncoder.encode("Admin1!"));
            admin.setRole("ADMIN"); // ou Role.ADMIN selon ton type de champ
            userRepository.save(admin);
        }
    };
}

}
