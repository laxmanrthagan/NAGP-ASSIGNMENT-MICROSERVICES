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
public class TransactionEntityToDTOTransformer implements Function<Transaction, TransactionDTO> {
	
	@Override
	public TransactionDTO apply(Transaction transaction) {
		TransactionDTO transactionDTO = new TransactionDTO();
		transactionDTO.setTradingAccountNumber(transaction.getAccount().getTradingAccountNumber());
		transactionDTO.setTransactionAmount(transaction.getTransactionAmount());
		transactionDTO.setTransactionDate(transaction.getTransactionDate());
		transactionDTO.setTransactionId(transaction.getTransactionId());
		transactionDTO.setTransactionType(transaction.getTransactionType());
		return transactionDTO;
	}

}
