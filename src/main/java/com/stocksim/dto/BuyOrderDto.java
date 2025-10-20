package com.stocksim.dto;

import lombok.Data;

@Data
public class BuyOrderDto {

    private Integer userId;
    private String stockId;
    private Double buyPrice;
    private Integer quantity;


}
