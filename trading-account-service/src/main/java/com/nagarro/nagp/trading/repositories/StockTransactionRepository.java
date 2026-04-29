package com.nagarro.nagp.trading.repositories;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.nagarro.nagp.trading.entity.StockTransaction;

/**
 * @author laxmanthagan
 *
 */
public interface StockTransactionRepository extends PagingAndSortingRepository<StockTransaction, Long>{

}
