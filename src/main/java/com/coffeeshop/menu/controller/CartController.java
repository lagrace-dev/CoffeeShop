package com.coffeeshop.menu.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.coffeeshop.menu.repository.ProductRepository;
import com.coffeeshop.menu.model.Cart;
import com.coffeeshop.menu.model.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping ("/api/cart")
public class CartController {
    
private final ProductRepository productRepository;

public CartController(ProductRepository productRepository) {
    this.productRepository = productRepository;
}
private Cart getCart(HttpSession session){
    Cart cart = (Cart) session.getAttribute("cart");
    if (cart == null) {
        cart = new Cart();
        session.setAttribute("cart", cart);
    }
    return cart;
}
@GetMapping 
public ResponseEntity<Cart> getCartDetailsResponseEntity(HttpSession session) {
    Cart cart = getCart(session);
    return ResponseEntity.ok(cart);

}
@PostMapping("/add")
public ResponseEntity<Cart> addToCart(@RequestParam int productId,@RequestParam int quantity, HttpSession session) {
   Product product = productRepository.findById(productId).orElse(null);

   if (product == null) {
        return ResponseEntity.notFound().build();
    }
    Cart cart = getCart(session);
    cart.addItem(product, quantity);
    return ResponseEntity.ok(cart);
}
@DeleteMapping("/remove/{id}")
    public ResponseEntity<Cart> removeFromCart(@PathVariable int id, HttpSession session) {
        Cart cart = getCart(session);
        cart.removeItem(id);
        return ResponseEntity.ok(cart);
    }
}
