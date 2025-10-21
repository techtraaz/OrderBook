package com.stocksim.service;

import com.stocksim.dto.ApiResponse;
import com.stocksim.dto.BuyOrderDto;
import com.stocksim.dto.SellOrderDto;

import org.springframework.http.ResponseEntity;


public interface OrderBookService {

    ResponseEntity<ApiResponse> getStockByStockId(String symbol);

    ResponseEntity<ApiResponse> getAllStocks();

    ResponseEntity<ApiResponse> placeSellOrder(SellOrderDto sellOrderReq);

    ResponseEntity<ApiResponse> placeBuyOrder(BuyOrderDto buyOrderReq);


}
