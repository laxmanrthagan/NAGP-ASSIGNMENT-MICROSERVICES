package com.nagarro.nagp.bank.transformers;

import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.nagarro.nagp.bank.dto.response.TransactionDTO;
import com.nagarro.nagp.bank.entity.Transaction;

/**
 * @author laxmanthagan
 *
 */
@Component
public class TransactionDTOToEntityTransformer implements Function<TransactionDTO, Transaction> {

	@Override
	public Transaction apply(TransactionDTO transactionDTO) {
		Transaction transaction = new Transaction();
		transaction.setTransactionAmount(transactionDTO.getTransactionAmount());
		transaction.setTransactionDate(transactionDTO.getTransactionDate());
		transaction.setTransactionId(transactionDTO.getTransactionId());
		transaction.setTransactionType(transactionDTO.getTransactionType());
		return transaction;
	}
}
