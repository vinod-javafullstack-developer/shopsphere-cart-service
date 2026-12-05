
package com.cart_service.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "carts")
@Getter
@Setter
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String uuid = UUID.randomUUID().toString();

    private long userId;

    public long getId() {
        return id;
    }

    public Cart setId(long id) {
        this.id = id;
        return this;
    }

    public String getUuid() {
        return uuid;
    }

    public Cart setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    public long getUserId() {
        return userId;
    }

    public Cart setUserId(long userId) {
        this.userId = userId;
        return this;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public Cart setItems(List<CartItem> items) {
        this.items = items;
        return this;
    }

    @OneToMany(
            mappedBy = "cart",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<CartItem> items = new ArrayList<>();
}
