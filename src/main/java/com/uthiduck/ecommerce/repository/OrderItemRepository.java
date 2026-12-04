package com.uthiduck.ecommerce.repository;

import com.uthiduck.ecommerce.modal.Order;
import com.uthiduck.ecommerce.modal.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
