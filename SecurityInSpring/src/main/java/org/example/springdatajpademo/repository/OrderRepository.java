package org.example.springdatajpademo.repository;

import org.example.springdatajpademo.entities.Order;
import org.example.springdatajpademo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
