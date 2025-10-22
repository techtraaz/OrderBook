package com.stocksim.controller;

import com.stocksim.dto.ApiResponse;
import com.stocksim.dto.BuyOrderDto;
import com.stocksim.dto.SellOrderDto;
import com.stocksim.entity.SellOrder;
import com.stocksim.enums.SortOrder;
import com.stocksim.service.OrderBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orderbook")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class OrderBookController {

    private final OrderBookService orderBookService;

    @GetMapping("getstock/byid/{id}")
    ResponseEntity<ApiResponse> getStockByStockId(@PathVariable String id){
        return orderBookService.getStockByStockId(id);
    }

    @GetMapping("/getstock/all")
    ResponseEntity<ApiResponse> getAllStocks(){
        return orderBookService.getAllStocks();
    }

    @PostMapping("order/sell")
    ResponseEntity<ApiResponse> sellOrder(@RequestBody SellOrderDto sellOrderDto){
        return orderBookService.placeSellOrder(sellOrderDto);
    }

    @PostMapping("order/buy")
    ResponseEntity<ApiResponse> buyOrder(@RequestBody BuyOrderDto buyOrderDto){
        return orderBookService.placeBuyOrder(buyOrderDto);
    }

    @PostMapping("/orders/filter")
    ResponseEntity<ApiResponse> filterOrders(@RequestParam(defaultValue = "DESC") SortOrder sortOrder){
        return orderBookService.filterByTime(sortOrder);
    }



}
