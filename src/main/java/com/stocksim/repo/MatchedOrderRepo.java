package com.stocksim.repo;

import com.stocksim.entity.MatchedOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchedOrderRepo extends JpaRepository<MatchedOrder,Integer> {



}
