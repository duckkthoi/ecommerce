package com.uthiduck.ecommerce.service;

import com.uthiduck.ecommerce.modal.Cart;
import com.uthiduck.ecommerce.modal.CartItem;
import com.uthiduck.ecommerce.modal.Product;
import com.uthiduck.ecommerce.modal.User;

public interface CartServoce {
    public CartItem addCartItem(
            User user,
            Product product,
            String size,
            int quantity
    );
    public Cart findUserCart(User user);
}
