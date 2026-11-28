package com.coffeeshop.menu.service;
import java.time.LocalDateTime;
import java.util.ArrayList;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import com.coffeeshop.menu.model.Cart;
import com.coffeeshop.menu.model.CartItem;
import com.coffeeshop.menu.model.Order;
import com.coffeeshop.menu.model.OrderItem;
import com.coffeeshop.menu.repository.OrderRepository;
import com.coffeeshop.menu.repository.UserRepository;
import com.coffeeshop.menu.model.User;
@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }
    @Override
    @Transactional
    public Order createOrderFromCart(int userId, Cart cart) {
        if (cart == null || cart.getItems().isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        Order order = new Order();
        order.setUser(user);
        order.setStatus("Pending");
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(cart.getTotalAmount());
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setProduct(cartItem.getProduct());
                orderItem.setQuantity(cartItem.getQuantity());
                orderItem.setPrice(cartItem.getProduct().getPrice());
                orderItems.add(orderItem);
            }
            order.setItems(orderItems);
        return orderRepository.save(order);
    }
    @Override 
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    @Override
    public List<Order> getOrdersByUserId(int userId) {
    return orderRepository.findByUserId(userId);
}
    @Override 
    public Order getOrderById(int id) {
        return orderRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Order not found"));
    }
    @Override 
    @Transactional
    public Order updateOrderStatus(int orderId, String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status cannot be empty");
        }
        Order order = getOrderById(orderId);
        order.setStatus(status.trim());
        return orderRepository.save(order);
    }
}
