package com.example.java_web_ss14_b2.repository;

import com.example.java_web_ss14_b2.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}