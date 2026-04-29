package com.nagarro.nagp.bank.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.nagarro.nagp.bank.entity.Account;

/**
 * @author laxmanthagan
 *
 */
@Repository 
public interface AccountRepository extends PagingAndSortingRepository<Account, Long> {
	Optional<Account> findById(Long id);
	List<Account> findAll();
	Optional<Account> findByAccountNumber(Long id);
}
