package com.retail.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Order {

    @Id
    @GeneratedValue(
            strategy =
                    GenerationType.IDENTITY
    )

    private Long id;

    private String customer;

    private String status;

    private String amount;

    private String product;

    private Integer quantity;

    private String address;

    private String date;
}