package com.tnsif.OrderService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.OrderService.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
