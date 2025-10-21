package com.stocksim.repo;

import com.stocksim.entity.SellOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SellOrderRepo extends JpaRepository<SellOrder,Integer> {

    List<SellOrder> getSellOrdersByStockId(String stockId);


}
