package com.coffeeshop.menu.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

import com.coffeeshop.menu.service.OrderService;
import com.coffeeshop.menu.model.Cart;
import com.coffeeshop.menu.model.Order;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;

@RestController 
@RequestMapping("/api/orders")
public class OrderController {
        
        private final OrderService orderService;

        public OrderController(OrderService orderService) {
            this.orderService = orderService;
        }

        @PostMapping
        public ResponseEntity<?> checkout(@RequestParam int userId, HttpSession session){

            Cart cart = (Cart) session.getAttribute("cart");
            
            try {
                Order savedOrder = orderService.createOrderFromCart(userId, cart);
                cart.clear();
                return ResponseEntity.ok(savedOrder);
            }
            catch (IllegalStateException | IllegalArgumentException e){
                return ResponseEntity.badRequest().body(e.getMessage());
            }
        }
        @GetMapping()
        public ResponseEntity<List<Order>> getAllOrders() {
            return ResponseEntity.ok(orderService.getAllOrders());
        }
        @GetMapping("/user/{userId}")
        public ResponseEntity<List<Order>> getOrdersByUserId(@PathVariable int userId) {
            return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
        }
        @PatchMapping("/{orderId}/status")
        public ResponseEntity<?> updateOrderStatus(
            @PathVariable int orderId, 
            @RequestParam String status) {
            try {
                Order updatedOrder = orderService.updateOrderStatus(orderId, status);
                return ResponseEntity.ok(updatedOrder);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
            }
        }
        
}
