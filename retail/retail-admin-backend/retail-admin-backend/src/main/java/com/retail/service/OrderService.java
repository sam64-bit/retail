package com.retail.service;

import com.retail.entity.Order;
import com.retail.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public List<Order> getOrders() {
        return repository.findAll();
    }

    public Order addOrder(Order order) {
        return repository.save(order);
    }
    // ================= UPDATE ORDER =================

    public Order updateOrder(
            Long id,
            Order updatedOrder
    ) {

        Order existing =
                repository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Order not found"
                                )
                        );

        existing.setCustomer(
                updatedOrder.getCustomer()
        );

        existing.setStatus(
                updatedOrder.getStatus()
        );

        existing.setAmount(
                updatedOrder.getAmount()
        );

        existing.setProduct(
                updatedOrder.getProduct()
        );

        existing.setQuantity(
                updatedOrder.getQuantity()
        );

        existing.setAddress(
                updatedOrder.getAddress()
        );

        existing.setDate(
                updatedOrder.getDate()
        );

        return repository.save(
                existing
        );
    }

// ================= DELETE ORDER =================

    public void deleteOrder(
            Long id
    ) {

        Order order =
                repository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Order not found"
                                )
                        );

        repository.delete(order);
    }
}