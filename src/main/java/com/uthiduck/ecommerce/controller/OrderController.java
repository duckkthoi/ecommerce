package com.uthiduck.ecommerce.controller;

import com.uthiduck.ecommerce.service.OrderService;
import com.uthiduck.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;
}
