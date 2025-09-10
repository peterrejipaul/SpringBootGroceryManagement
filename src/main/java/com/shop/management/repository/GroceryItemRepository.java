package com.shop.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shop.management.entity.GroceryItem;


public interface GroceryItemRepository extends JpaRepository<GroceryItem, Long> {
}