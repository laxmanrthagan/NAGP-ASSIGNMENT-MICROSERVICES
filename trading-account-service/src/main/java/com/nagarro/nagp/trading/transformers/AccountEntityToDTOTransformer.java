package com.nagarro.nagp.trading.transformers;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.google.common.base.Function;
import com.nagarro.nagp.trading.dto.response.AccountDTO;
import com.nagarro.nagp.trading.entity.Account;

/**
 * @author laxmanthagan
 *
 */
@Component
public class AccountEntityToDTOTransformer implements Function<Account,AccountDTO> {

	@Autowired
	TransactionEntityToDTOTransformer transactionEntityToDTOTransformer;
	
	@Override
	public AccountDTO apply(Account account) {
		AccountDTO accountDTO = new AccountDTO();
		accountDTO.setAccountOpenedTs(account.getAccountOpenedTs());
		accountDTO.setAccountStatus(account.getAccountStatus());
		accountDTO.setAccountType(account.getAccountType());
		accountDTO.setBalanceAmount(account.getBalanceAmount());
		accountDTO.setLastUpdatedTs(account.getLastUpdatedTs());
		accountDTO.setTraderName(account.getTrader().getTraderName());
		accountDTO.setTradingAccountNumber(account.getTradingAccountNumber());
		accountDTO.setTransactions(account.getTransactions().stream().map(transaction->transactionEntityToDTOTransformer.apply(transaction)).collect(Collectors.toList()));
		return accountDTO;
	}

}
