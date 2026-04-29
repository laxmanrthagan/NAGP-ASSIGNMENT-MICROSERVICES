package com.nagarro.nagp.trading.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.nagarro.nagp.trading.entity.Trader;

/**
 * @author laxmanthagan
 *
 */
@Repository
public interface TraderRepository extends PagingAndSortingRepository<Trader, Long> {
  Optional<Trader> findByTraderId(Long traderId);
  List<Trader> findAll();
}
