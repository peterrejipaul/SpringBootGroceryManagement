package com.shop.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shop.management.entity.Order;


public interface OrderRepository extends JpaRepository<Order, Long> {
}