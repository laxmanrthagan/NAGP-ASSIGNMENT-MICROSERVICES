package com.nagarro.nagp.stock.exchange.repositories;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.nagarro.nagp.stock.exchange.entity.StockExchange;

/**
 * @author laxmanthagan
 *
 */
public interface StockExchangeRepository extends PagingAndSortingRepository<StockExchange, Long> {

}
