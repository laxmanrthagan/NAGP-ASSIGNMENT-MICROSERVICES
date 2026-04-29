package com.nagarro.nagp.trading.repositories;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.nagarro.nagp.trading.entity.Transaction;

/**
 * @author laxmanthagan
 *
 */
public interface TransactionRepository  extends PagingAndSortingRepository<Transaction, Long>{

}
