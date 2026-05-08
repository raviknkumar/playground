package com.example.graphqlapp.repository;

import com.example.graphqlapp.model.*;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EcommerceRepository {

    private final Map<Long, User> users = new HashMap<>();
    private final Map<Long, Item> items = new HashMap<>();
    private final Map<Long, Order> orders = new HashMap<>();

    private final AtomicLong userId = new AtomicLong(1);
    private final AtomicLong itemId = new AtomicLong(1);
    private final AtomicLong orderId = new AtomicLong(1);

    public User createUser(String name, String email) {
        Long id = userId.getAndIncrement();
        User user = new User(id, name, email);
        users.put(id, user);
        return user;
    }

    public Collection<User> getUsers() {
        return users.values();
    }

    public User getUser(Long id) {
        return users.get(id);
    }

    public User updateUser(Long id, String name, String email) {
        User user = users.get(id);

        if (user == null) return null;

        user.setName(name);
        user.setEmail(email);

        return user;
    }

    public boolean deleteUser(Long id) {
        return users.remove(id) != null;
    }

    public Item createItem(String name, Double price) {
        Long id = itemId.getAndIncrement();
        Item item = new Item(id, name, price);
        items.put(id, item);
        return item;
    }

    public Collection<Item> getItems() {
        return items.values();
    }

    public Item getItem(Long id) {
        return items.get(id);
    }

    public Order createOrder(Long userId) {
        Long id = orderId.getAndIncrement();
        Order order = new Order(id, userId);
        orders.put(id, order);
        return order;
    }

    public Collection<Order> getOrders() {
        return orders.values();
    }

    public Order getOrder(Long id) {
        return orders.get(id);
    }

    public Order addItemToOrder(Long orderId, Long itemId) {
        Order order = orders.get(orderId);
        Item item = items.get(itemId);

        if (order != null && item != null) {
            order.getItems().add(item);
        }

        return order;
    }

    public Order removeItemFromOrder(Long orderId, Long itemId) {
        Order order = orders.get(orderId);

        if (order != null) {
            order.getItems().removeIf(i -> i.getId().equals(itemId));
        }

        return order;
    }

    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        Order order = orders.get(orderId);

        if (order != null) {
            order.setStatus(status);
        }

        return order;
    }
}
