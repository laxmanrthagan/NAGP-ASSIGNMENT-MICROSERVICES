package com.nagarro.nagp.bank.transformers;

import org.springframework.stereotype.Component;

import com.google.common.base.Function;
import com.nagarro.nagp.bank.dto.response.AccountDTO;
import com.nagarro.nagp.bank.entity.Account;

/**
 * @author laxmanthagan
 *
 */
@Component
public class AccountDTOToEntityTransformer implements Function<AccountDTO, Account> {


	@Override
	public Account apply(AccountDTO accountDTO) {
		Account account = new Account();
		account.setAccountNumber(accountDTO.getAccountNumber());
		account.setAccountStatus(accountDTO.getAccountStatus());
		account.setBalanceAmount(accountDTO.getBalanceAmount());
		account.setRemarks(accountDTO.getRemarks());
		account.setAccountOpenedTs(accountDTO.getAccountOpenedTs());
		account.setAccountType(accountDTO.getAccountType());
		account.setBalanceAmount(accountDTO.getBalanceAmount());
		account.setLastUpdatedTs(null);
		account.setRemarks(null);
		return account;
	}

}
