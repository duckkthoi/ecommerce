package com.uthiduck.ecommerce.repository;

import com.uthiduck.ecommerce.modal.Cart;
import com.uthiduck.ecommerce.modal.CartItem;
import com.uthiduck.ecommerce.modal.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    CartItem findByCartAndProductAndSize(Cart cart, Product product, String size);
}
