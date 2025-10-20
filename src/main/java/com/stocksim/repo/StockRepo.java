package com.stocksim.repo;

import com.stocksim.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StockRepo extends JpaRepository<Stock, String> {

    Optional<Stock> findByStockId(String stockId);




}
