package com.nagarro.nagp.trading.transformers;

import org.springframework.stereotype.Component;

import com.google.common.base.Function;
import com.nagarro.nagp.trading.dto.response.TransactionDTO;
import com.nagarro.nagp.trading.entity.Transaction;

/**
 * @author laxmanthagan
 *
 */
@Component
public class TransactionDTOToEntityTransformer implements Function<TransactionDTO,Transaction> {

	@Override
	public Transaction apply(TransactionDTO transactionDTO) {
		Transaction transaction = new Transaction();
		return transaction;
	}

}
