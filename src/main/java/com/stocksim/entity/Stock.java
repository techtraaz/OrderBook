package com.stocksim.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name = "stock")
public class Stock {

    @Column(name = "stock_id")
    @Id
    private String stockId;

    @Column(name = "stock_name")
    private String stockName;

}
