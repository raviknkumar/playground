package com.example.graphqlapp.controller;

import com.example.graphqlapp.model.*;
import com.example.graphqlapp.repository.EcommerceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.Collection;

@Controller
public class EcommerceController {

    @Autowired
    private EcommerceRepository repository;

    @QueryMapping
    public Collection<User> users() {
        return repository.getUsers();
    }

    @QueryMapping
    public User user(@Argument Long id) {
        return repository.getUser(id);
    }

    @QueryMapping
    public Collection<Item> items() {
        return repository.getItems();
    }

    @QueryMapping
    public Item item(@Argument Long id) {
        return repository.getItem(id);
    }

    @QueryMapping
    public Collection<Order> orders() {
        return repository.getOrders();
    }

    @QueryMapping
    public Order order(@Argument Long id) {
        return repository.getOrder(id);
    }

    @MutationMapping
    public User createUser(
            @Argument String name,
            @Argument String email) {

        return repository.createUser(name, email);
    }

    @MutationMapping
    public User updateUser(
            @Argument Long id,
            @Argument String name,
            @Argument String email) {

        return repository.updateUser(id, name, email);
    }

    @MutationMapping
    public Boolean deleteUser(@Argument Long id) {
        return repository.deleteUser(id);
    }

    @MutationMapping
    public Item createItem(
            @Argument String name,
            @Argument Double price) {

        return repository.createItem(name, price);
    }

    @MutationMapping
    public Order createOrder(@Argument Long userId) {
        return repository.createOrder(userId);
    }

    @MutationMapping
    public Order addItemToOrder(
            @Argument Long orderId,
            @Argument Long itemId) {

        return repository.addItemToOrder(orderId, itemId);
    }

    @MutationMapping
    public Order removeItemFromOrder(
            @Argument Long orderId,
            @Argument Long itemId) {

        return repository.removeItemFromOrder(orderId, itemId);
    }

    @MutationMapping
    public Order updateOrderStatus(
            @Argument Long orderId,
            @Argument OrderStatus status) {

        return repository.updateOrderStatus(orderId, status);
    }
}
