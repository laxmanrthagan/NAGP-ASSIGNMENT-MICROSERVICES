package com.nagarro.nagp.bank.transformers;

import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nagarro.nagp.bank.dto.response.AccountDTO;
import com.nagarro.nagp.bank.dto.response.TransactionDTO;
import com.nagarro.nagp.bank.entity.Account;
import com.nagarro.nagp.bank.entity.Transaction;

/**
 * @author laxmanthagan
 *
 */
@Component
public class TransactionEntityToDTOTransformer implements Function<Transaction, TransactionDTO> {

	@Autowired
	AccountEntityToDTOTransformer accountEntityToDTOTransformer;
	
	@Override
	public TransactionDTO apply(Transaction transaction) {
		TransactionDTO transactionDTO = new TransactionDTO();
		transactionDTO.setAccountNumber(transaction.getAccount().getAccountNumber());
		transactionDTO.setTransactionAmount(transaction.getTransactionAmount());
		transactionDTO.setTransactionDate(transaction.getTransactionDate());
		transactionDTO.setTransactionId(transaction.getTransactionId());
		transactionDTO.setTransactionType(transaction.getTransactionType());
		return transactionDTO;
	}
	
	public AccountDTO convert(Account account) {
		AccountDTO accountDTO = new AccountDTO();
		accountDTO.setAccountNumber(account.getAccountNumber());
		accountDTO.setAccountOpenedTs(account.getAccountOpenedTs());
		accountDTO.setAccountStatus(account.getAccountStatus());
		accountDTO.setAccountType(account.getAccountType());
		accountDTO.setBalanceAmount(account.getBalanceAmount());
		accountDTO.setCustomerName(account.getCustomer().getCustomerName());
		accountDTO.setLastUpdatedTs(account.getLastUpdatedTs());
		accountDTO.setRemarks(account.getRemarks());
		return accountDTO;
	}
}
