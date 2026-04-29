package com.nagarro.nagp.trading.transformers;

import org.springframework.stereotype.Component;

import com.google.common.base.Function;
import com.nagarro.nagp.trading.dto.response.StockTransactionDTO;
import com.nagarro.nagp.trading.entity.StockTransaction;

/**
 * @author laxmanthagan
 *
 */
@Component
public class StockTransactionEntityToDTOTransformer implements Function<StockTransaction, StockTransactionDTO> {

	@Override
	public StockTransactionDTO apply(StockTransaction stockTransaction) {
		StockTransactionDTO stockTransactionDTO = new StockTransactionDTO();
		stockTransactionDTO.setNumberOfShare(stockTransaction.getNumberOfShare());
		stockTransactionDTO.setPricePerShare(stockTransaction.getPricePerShare());
		stockTransactionDTO.setStockName(stockTransaction.getStock().getStockName());
		stockTransactionDTO.setStockTransactionId(stockTransaction.getStockTransactionId());
		stockTransactionDTO.setTransactionDate(stockTransaction.getTransactionDate());
		stockTransactionDTO.setTransactionType(stockTransaction.getTransactionType());
		return stockTransactionDTO;
	}

}
