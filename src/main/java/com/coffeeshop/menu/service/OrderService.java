package com.coffeeshop.menu.service;
import java.util.List;
import com.coffeeshop.menu.model.Cart;
import com.coffeeshop.menu.model.Order;

public interface OrderService {
    Order createOrderFromCart(int userId, Cart cart);

    List<Order> getAllOrders();

    List<Order> getOrdersByUserId(int userId);

    Order getOrderById(int orderId);

    Order updateOrderStatus(int orderId, String status);   
    
}
