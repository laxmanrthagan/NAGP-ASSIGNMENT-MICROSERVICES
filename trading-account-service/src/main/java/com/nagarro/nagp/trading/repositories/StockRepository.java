package com.nagarro.nagp.trading.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.nagarro.nagp.trading.entity.Stock;

/**
 * @author laxmanthagan
 *
 */
public interface StockRepository extends PagingAndSortingRepository<Stock, Long>{
   Optional<Stock> findByStockId(Long id);
   Optional<Stock> findByStockSymbol(String stockSymbol);
   List<Stock> findAll();
}
