package com.stocksim.service.impl;

import com.stocksim.dto.ApiResponse;
import com.stocksim.dto.BuyOrderDto;
import com.stocksim.dto.SellOrderDto;
import com.stocksim.entity.BuyOrder;
import com.stocksim.entity.SellOrder;
import com.stocksim.entity.Stock;
import com.stocksim.repo.BuyOrderRepo;
import com.stocksim.repo.SellOrderRepo;
import com.stocksim.repo.StockRepo;
import com.stocksim.service.OrderBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderBookServiceImpl implements OrderBookService {

    private final StockRepo stockRepo;
    private final SellOrderRepo sellOrderRepo;
    private final BuyOrderRepo buyOrderRepo;
    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public ResponseEntity<ApiResponse> getStockByStockId(String symbol) {


        Optional<Stock> stock = stockRepo.findByStockId(symbol);

        if(!stock.isPresent()) {
            ApiResponse apiResponse = new ApiResponse("error","No Stock Found",null);
            return ResponseEntity.ok(apiResponse);
        }

        ApiResponse apiResponse = new ApiResponse("success","Stock Found",stock);
        return ResponseEntity.ok(apiResponse);

    }

    @Override
    public ResponseEntity<ApiResponse> getAllStocks(){

        List<Stock> stocks = stockRepo.findAll();

        if(stocks.isEmpty()){
            ApiResponse apiResponse = new ApiResponse("error","No Stock Found",null);
            return ResponseEntity.ok(apiResponse);
        }

        ApiResponse apiResponse = new ApiResponse("success","Stock Found",stocks);
        return ResponseEntity.ok(apiResponse);

    }

    @Override
    public ResponseEntity<ApiResponse> placeSellOrder(SellOrderDto  sellOrderReq) {

        Optional<Stock> stock = stockRepo.findByStockId(sellOrderReq.getStockId());

        if(!stock.isPresent()) {
            ApiResponse apiResponse = new ApiResponse("error","Invalid Stock Id",null);
            return ResponseEntity.ok(apiResponse);
        }

        SellOrder sellOrder = SellOrder.builder()
                .userId(sellOrderReq.getUserId())
                .stockId(sellOrderReq.getStockId())
                .sellPrice(sellOrderReq.getSellPrice())
                .quantity(sellOrderReq.getQuantity())
                .dateTime(LocalDateTime.now())
                .build();

        SellOrder savedOrder = sellOrderRepo.save(sellOrder);

        messagingTemplate.convertAndSend("/topic/orders", sellOrder);

        ApiResponse apiResponse = new ApiResponse("success","Order Placed",savedOrder);
        return ResponseEntity.ok(apiResponse);


    }


    @Override
    public ResponseEntity<ApiResponse> placeBuyOrder(BuyOrderDto buyOrderReq) {

        Optional<Stock> stock = stockRepo.findByStockId(buyOrderReq.getStockId());

        if(!stock.isPresent()) {
            ApiResponse apiResponse = new ApiResponse("error","Invalid Stock Id",null);
            return ResponseEntity.ok(apiResponse);
        }

        BuyOrder buyOrder = BuyOrder.builder()
                .userId(buyOrderReq.getUserId())
                .stockId(buyOrderReq.getStockId())
                .buyPrice(buyOrderReq.getBuyPrice())
                .quantity(buyOrderReq.getQuantity())
                .dateTime(LocalDateTime.now())
                .build();

        BuyOrder savedOrder = buyOrderRepo.save(buyOrder);

        ApiResponse apiResponse = new ApiResponse("success","Order Placed",savedOrder);
        return ResponseEntity.ok(apiResponse);


    }




}
