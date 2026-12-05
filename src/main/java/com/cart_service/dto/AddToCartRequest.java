package com.cart_service.dto;

import java.math.BigDecimal;

public class AddToCartRequest {

    private Long productId;
    private Long brandId;
    private Integer quantity;
    private BigDecimal price;

    public Long getProductId() {
        return productId;
    }

    public AddToCartRequest setProductId(Long productId) {
        this.productId = productId;
        return this;
    }

    public Long getBrandId() {
        return brandId;
    }

    public AddToCartRequest setBrandId(Long brandId) {
        this.brandId = brandId;
        return this;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public AddToCartRequest setQuantity(Integer quantity) {
        this.quantity = quantity;
        return this;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public AddToCartRequest setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }
}

