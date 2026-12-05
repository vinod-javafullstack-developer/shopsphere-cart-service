
package com.cart_service.service;

import com.cart_service.dto.AddToCartRequest;
import com.cart_service.entity.Cart;
import com.cart_service.entity.CartItem;
import com.cart_service.repository.CartRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    // Add product to cart
    @Transactional
    public Cart addToCart(String uuid, AddToCartRequest request) {

        Cart cart;

        // 1. Check UUID
        if (uuid == null || uuid.isEmpty()) {

            uuid = UUID.randomUUID().toString();

            cart = new Cart();
            cart.setUuid(uuid);

        } else {

            cart = cartRepository.findByUuid(uuid)
                                 .orElse(null);

            if (cart == null) {
                cart = new Cart();
                cart.setUuid(uuid);
            }
        }

        // 2. Check if product already exists
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item ->
                        item.getProductId() == request.getProductId())
                .findFirst();

        // 3. Update quantity or add new item
        if (existingItem.isPresent()) {

            CartItem item = existingItem.get();

            item.setQuantity(
                    item.getQuantity() + request.getQuantity()
            );

        } else {

            CartItem newItem = new CartItem();

            newItem.setProductId(request.getProductId());
            newItem.setQuantity(request.getQuantity());
            newItem.setPrice(request.getPrice());
            newItem.setCart(cart);

            cart.getItems().add(newItem);
        }

        // 4. Save cart and cart items
        return cartRepository.save(cart);
    }

    // Get cart details
    @Transactional(readOnly = true)
    public Cart getCart(String uuid) {

        return cartRepository.findByUuid(uuid)
                .orElseThrow(() ->
                        new RuntimeException("Cart not found"));
    }
    public BigDecimal calculateCartTotal(String uuid) {

        Cart cart = getCart(uuid);

        return cart.getItems().stream()
                .map(item -> item.getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
