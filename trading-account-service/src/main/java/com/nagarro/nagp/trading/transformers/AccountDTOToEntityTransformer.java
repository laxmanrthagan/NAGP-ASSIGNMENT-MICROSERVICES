package com.nagarro.nagp.trading.transformers;

import org.springframework.stereotype.Component;

import com.google.common.base.Function;
import com.nagarro.nagp.trading.dto.response.AccountDTO;
import com.nagarro.nagp.trading.entity.Account;

/**
 * @author laxmanthagan
 *
 */
@Component
public class AccountDTOToEntityTransformer implements Function<AccountDTO,Account> {

	@Override
	public Account apply(AccountDTO accountDTO) {
		Account account = new Account();
		return account;
	}

}
