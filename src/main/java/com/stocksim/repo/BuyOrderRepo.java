package com.stocksim.repo;


import com.stocksim.entity.BuyOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BuyOrderRepo extends JpaRepository<BuyOrder,Integer> {


}
