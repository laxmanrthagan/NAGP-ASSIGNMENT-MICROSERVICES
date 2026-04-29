package com.nagarro.nagp.bank.database.config;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nagarro.nagp.bank.entity.Account;
import com.nagarro.nagp.bank.entity.Customer;
import com.nagarro.nagp.bank.entity.Transaction;
import com.nagarro.nagp.bank.repositories.AccountRepository;
import com.nagarro.nagp.bank.repositories.CustomerRepository;
import com.nagarro.nagp.bank.repositories.TransactionRepository;

/**
 * @author laxmanthagan
 *
 */
@Configuration
public class LoadDatabase {
	private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

	@Bean
	CommandLineRunner initDatabase(AccountRepository accountRepository, CustomerRepository customerRepository,
			TransactionRepository transactionRepository) {
		return args -> {
			Customer customer = new Customer();
			customer.setCustomerName("Laxman Thagan");
			customer.setCustomerAddress("7873 Echo Springs Rd");
			customer.setCustomerEmail("laxman.thagan@nagarro.com");
			customer.setCustomerType("INDIVIDUAL");
			customer.setUserName("laxmanrthagan");
			customer.setPassword("nagarro");
			customer = customerRepository.save(customer);
			log.info("Preloading " + customer);
			Account account = new Account();
			account.setAccountOpenedTs(new Date());
			account.setAccountStatus("ACTIVE");
			account.setAccountType("CHECKING");
			account.setBalanceAmount(100.0d);
			account.setCustomer(customer);
			account.setLastUpdatedTs(new Date());
			account.setRemarks("New Account");
			account = accountRepository.save(account);
			log.info("Preloading " + account);
			Transaction transaction = new Transaction();
			transaction.setAccount(account);
			transaction.setTransactionAmount(100.0d);
			transaction.setTransactionDate(new Date());
			transaction.setTransactionType("DEPOSIT");
			transactionRepository.save(transaction);
			log.info("Preloading " + transaction);
		};
	}
}
