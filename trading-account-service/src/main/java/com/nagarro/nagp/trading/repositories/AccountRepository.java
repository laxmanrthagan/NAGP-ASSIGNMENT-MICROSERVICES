package com.nagarro.nagp.trading.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.nagarro.nagp.trading.entity.Account;
import com.nagarro.nagp.trading.entity.Trader;

/**
 * @author laxmanthagan
 *
 */
public interface AccountRepository extends PagingAndSortingRepository<Account, Long>{
	List<Account> findAll();
	Optional<Account> findByTradingAccountNumber(Long id);
	List<Account> findByTrader(Trader trader);
}
