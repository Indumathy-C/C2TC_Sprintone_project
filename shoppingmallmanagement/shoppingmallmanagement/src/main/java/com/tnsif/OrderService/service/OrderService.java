/*package com.tnsif.OrderService.service;

import com.tnsif.OrderService.entity.Order;
import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order createOrder(Order order);
    List<Order> getAllOrders();
    Optional<Order> getOrderById(Long id);
    Order updateOrder(Long id, Order order);
    void deleteOrder(Long id);
    List<Order> getOrdersByCustomerName(String customerName);
}*/
package com.tnsif.OrderService.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.OrderService.entity.Order;
import com.tnsif.OrderService.repository.OrderRepository;

import jakarta.persistence.NoResultException;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    // Get all orders
    public List<Order> listAll() {
        return repository.findAll();
    }

    // Save a new order
    public void save(Order order) {
        repository.save(order);
    }

    // Get order by ID
    public Order get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoResultException("Order not found with ID: " + id));
    }

    // Delete order by ID
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NoResultException("Order not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    // Update order details
    public void update(Order order) {
        repository.save(order);
    }
}

