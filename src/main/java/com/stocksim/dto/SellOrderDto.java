package com.stocksim.dto;

import lombok.Data;


@Data
public class SellOrderDto {

    private Integer userId;
    private String stockId;
    private Double sellPrice;
    private Integer quantity;


}
