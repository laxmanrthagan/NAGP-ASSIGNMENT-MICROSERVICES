package com.nagarro.nagp.bank.repositories;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.nagarro.nagp.bank.entity.Customer;

/**
 * @author laxmanthagan
 *
 */
@Repository
public interface CustomerRepository extends PagingAndSortingRepository<Customer, Long> {

}
