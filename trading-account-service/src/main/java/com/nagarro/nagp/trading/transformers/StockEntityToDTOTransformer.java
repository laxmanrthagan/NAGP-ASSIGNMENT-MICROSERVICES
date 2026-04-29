package com.nagarro.nagp.trading.transformers;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.google.common.base.Function;
import com.nagarro.nagp.trading.dto.response.StockDTO;
import com.nagarro.nagp.trading.entity.Stock;

/**
 * @author laxmanthagan
 *
 */
@Component
public class StockEntityToDTOTransformer implements Function<Stock, StockDTO> {

	@Autowired
	StockTransactionEntityToDTOTransformer stockTransactionEntityToDTOTransformer;

	@Override
	public StockDTO apply(Stock stock) {
		StockDTO stockDTO = new StockDTO();
		stockDTO.setAvgPricePerShare(stock.getAvgPricePerShare());
		stockDTO.setMarketValue(stock.getMarketValue());
		stockDTO.setNumberOfShares(stock.getNumberOfShares());
		stockDTO.setStockId(stock.getStockId());
		stockDTO.setStockName(stock.getStockName());
		stockDTO.setStockSymbol(stock.getStockSymbol());
		stockDTO.setTraderName(stock.getTrader().getTraderName());
		stockDTO.setTraderId(stock.getTrader().getTraderId());
		stockDTO.setStockTransaction(stock.getStockTransaction().stream()
				.map(transaction -> stockTransactionEntityToDTOTransformer.apply(transaction))
				.collect(Collectors.toList()));
		return stockDTO;
	}

}
