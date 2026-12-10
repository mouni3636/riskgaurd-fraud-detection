package com.mouni.riskguardrail.repository;

import com.mouni.riskguardrail.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}