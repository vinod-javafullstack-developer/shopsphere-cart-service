
package com.cart_service.controller;

import com.cart_service.dto.AddToCartRequest;
import com.cart_service.entity.Cart;
import com.cart_service.service.CartService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Add product to cart
    @PostMapping("/add")
    public ResponseEntity<String> addToCart(
            @RequestHeader(value = "X-CART-ID", required = false) String uuid,
            @RequestBody AddToCartRequest request) {

        Cart cart = cartService.addToCart(uuid, request);

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-CART-ID", cart.getUuid());

        return ResponseEntity.ok()
                .headers(headers)
                .body("Product added to cart");
    }

    // Get cart details
    @GetMapping("/{uuid}")
    public ResponseEntity<Map<String, Object>> getCart(
            @PathVariable String uuid) {

        Cart cart = cartService.getCart(uuid);

        BigDecimal totalAmount =
                cartService.calculateCartTotal(uuid);

        Map<String, Object> response = new HashMap<>();

        response.put("id", cart.getId());
        response.put("uuid", cart.getUuid());
        response.put("userId", cart.getUserId());
        response.put("items", cart.getItems());
        response.put("totalAmount", totalAmount);

        return ResponseEntity.ok(response);
    }
    }

