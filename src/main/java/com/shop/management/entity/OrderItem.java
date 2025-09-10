package com.shop.management.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;


@Entity
@Data
public class OrderItem {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@ManyToOne(optional = false)
private Order order;


@ManyToOne(optional = false)
private GroceryItem groceryItem;


private Integer quantity;
private BigDecimal priceAtOrder; // store snapshot of price


// getters and setters
}
