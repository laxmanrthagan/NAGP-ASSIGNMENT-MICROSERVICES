package com.nagarro.nagp.bank.repositories;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.nagarro.nagp.bank.entity.Transaction;

/**
 * @author laxmanthagan
 *
 */
public interface TransactionRepository extends PagingAndSortingRepository<Transaction, Long>  {

}
