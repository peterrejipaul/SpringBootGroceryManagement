package com.shop.management.service;

import com.shop.management.dto.CreateOrderRequest;
import com.shop.management.dto.OrderItemRequest;
import com.shop.management.entity.*;
import com.shop.management.exception.ResourceNotFoundException;
import com.shop.management.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final CustomerService customerService;
    private final GroceryItemService itemService;

    public OrderService(OrderRepository orderRepo, CustomerService customerService, GroceryItemService itemService) {
        this.orderRepo = orderRepo;
        this.customerService = customerService;
        this.itemService = itemService;
    }

    public List<Order> list() {
        return orderRepo.findAll();
    }

    public Order get(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", id));
    }

    @Transactional
    public Order create(CreateOrderRequest req) {
        Customer customer = customerService.get(req.getCustomerId());
        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest itReq : req.getItems()) {
            GroceryItem item = itemService.get(itReq.getGroceryItemId());
            if (item.getQuantity() < itReq.getQuantity()) {
                throw new IllegalArgumentException("Not enough quantity for item id: " + item.getId());
            }

            // Reduce available stock
            item.setQuantity(item.getQuantity() - itReq.getQuantity());

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setGroceryItem(item);
            oi.setQuantity(itReq.getQuantity());
            oi.setPriceAtOrder(item.getPrice());

            order.getItems().add(oi);

            BigDecimal line = item.getPrice()
                    .multiply(BigDecimal.valueOf(itReq.getQuantity()));
            total = total.add(line);
        }

        order.setTotalPrice(total);
        return orderRepo.save(order);
    }

    public void delete(Long id) {
        orderRepo.delete(get(id));
    }
}
