package com.stocksim.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "buy_orders")
@Builder
public class BuyOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Integer OrderId;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "stock_id")
    private String stockId;

    @Column(name = "buy_price")
    private Double buyPrice;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "date_time")
    private LocalDateTime dateTime;

}
