package com.uthiduck.ecommerce.controller;

import com.uthiduck.ecommerce.service.CartItemService;
import com.uthiduck.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/cart")
public class CartController {
    private final CartService cartService;
    private final CartItemService cartItemService;


}
