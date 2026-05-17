package com.retail.controller;

import com.retail.entity.Order;
import com.retail.service.OrderService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin("*")
public class OrderController {

    private final OrderService service;

    // ================= GET ALL =================

    @GetMapping
    public List<Order> getOrders() {
        return service.getOrders();
    }

    // ================= ADD ORDER =================

    @PostMapping
    public Order addOrder(
            @RequestBody Order order
    ) {
        return service.addOrder(order);
    }

    // ================= UPDATE ORDER =================

    @PutMapping("/{id}")

    public Order updateOrder(
            @PathVariable Long id,
            @RequestBody Order order
    ) {

        return service.updateOrder(
                id,
                order
        );
    }

// ================= DELETE ORDER =================

    @DeleteMapping("/{id}")

    public String deleteOrder(
            @PathVariable Long id
    ) {

        service.deleteOrder(id);

        return "Order deleted successfully";
    }

}