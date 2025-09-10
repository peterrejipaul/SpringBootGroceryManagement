package com.shop.management.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Entity
@Data
public class GroceryItem {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String name;
private String category;
private BigDecimal price;
private Integer quantity;


@OneToMany(mappedBy = "groceryItem")
private List<OrderItem> orderItems = new ArrayList<>();


// getters and setters
}
