package com.example.graphqlapp.model;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private Long id;
    private Long userId;
    private List<Item> items = new ArrayList<>();
    private OrderStatus status;

    public Order() {}

    public Order(Long id, Long userId) {
        this.id = id;
        this.userId = userId;
        this.status = OrderStatus.CREATED;
    }

    public Double getTotal() {
        return items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
