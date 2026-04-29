package com.nagarro.nagp.bank.transformers;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.google.common.base.Function;
import com.nagarro.nagp.bank.dto.response.AccountDTO;
import com.nagarro.nagp.bank.entity.Account;

/**
 * @author laxmanthagan
 *
 */
@Component
public class AccountEntityToDTOTransformer implements Function<Account, AccountDTO> {

	@Autowired
	private TransactionEntityToDTOTransformer transactionEntityToDTOTransformer;
	
	@Override
	public AccountDTO apply(Account account) {
		AccountDTO accountDTO = new AccountDTO();
		accountDTO.setAccountNumber(account.getAccountNumber());
		accountDTO.setAccountOpenedTs(account.getAccountOpenedTs());
		accountDTO.setAccountStatus(account.getAccountStatus());
		accountDTO.setAccountType(account.getAccountType());
		accountDTO.setCustomerName(account.getCustomer().getCustomerName());
		accountDTO.setLastUpdatedTs(account.getLastUpdatedTs());
		accountDTO.setBalanceAmount(account.getBalanceAmount());
		accountDTO.setRemarks(account.getRemarks());
		if(null != account.getTransactions()) {
			accountDTO.setTransactions(account.getTransactions().stream().map(transaction->transactionEntityToDTOTransformer.apply(transaction)).collect(Collectors.toList()));
		}
		return accountDTO;
	}

}
