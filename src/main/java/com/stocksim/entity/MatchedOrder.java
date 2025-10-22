package com.stocksim.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "match_orders")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MatchedOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Integer OrderId;

    @Column(name = "stock_id")
    private String StockId;

    @Column(name = "quantity")
    private Integer Quantity;

    @Column(name = "matched_price")
    private Double MatchedPrice;

    @Column(name = "total")
    private Double total;

}
