package com.tnsif.OrderService.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tnsif.OrderService.entity.Order;
import com.tnsif.OrderService.service.OrderService;

import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    // Get all orders
    @GetMapping
    public List<Order> list() {
        return service.listAll();
    }

    // Add a new order
    @PostMapping
    public void add(@RequestBody Order order) {
        service.save(order);
    }

    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> get(@PathVariable Long id) {
        try {
            Order order = service.get(id);
            return new ResponseEntity<>(order, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete order by ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // Update order details
    @PutMapping("/{id}")
    public ResponseEntity<Order> update(@PathVariable Long id, @RequestBody Order updatedOrder) {
        try {
            Order exist = service.get(id);
            exist.setCustomerName(updatedOrder.getCustomerName());
            exist.setProductName(updatedOrder.getProductName());
            exist.setQuantity(updatedOrder.getQuantity());
            exist.setPrice(updatedOrder.getPrice());
            exist.setStatus(updatedOrder.getStatus());

            service.update(exist);
            return new ResponseEntity<>(exist, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
