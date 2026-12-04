package com.uthiduck.ecommerce.service;

import com.uthiduck.ecommerce.domain.OrderStatus;
import com.uthiduck.ecommerce.modal.Address;
import com.uthiduck.ecommerce.modal.Cart;
import com.uthiduck.ecommerce.modal.Order;
import com.uthiduck.ecommerce.modal.User;

import java.util.List;
import java.util.Set;

public interface OrderService {
    Set<Order> createOrder(User user, Address shippingAddress, Cart cart);
    Order findOrderById(Long id);
    List<Order> usersOrderHistory(Long userId);
    List<Order> sellersOrder(Long sellerId);
    Order updateOrderStatus(Long orderId, OrderStatus orderStatus);
    Order cancelOrder(Long orderId, User user);
}
