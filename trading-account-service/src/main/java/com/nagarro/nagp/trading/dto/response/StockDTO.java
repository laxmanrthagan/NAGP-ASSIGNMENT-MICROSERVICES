package com.nagarro.nagp.trading.dto.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

/**
 * @author laxmanthagan
 *
 */
@JsonInclude(Include.NON_NULL)
public class StockDTO {

	private Long stockId;
	private String stockName;
	private String stockSymbol;
	private Double numberOfShares;
	private String traderName;
	private Long traderId;
	private Double avgPricePerShare;
	private Double marketValue;
	private List<StockTransactionDTO> stockTransaction;

	public Long getStockId() {
		return stockId;
	}

	public void setStockId(Long stockId) {
		this.stockId = stockId;
	}

	public String getStockName() {
		return stockName;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
	}

	public Double getNumberOfShares() {
		return numberOfShares;
	}

	public void setNumberOfShares(Double numberOfShares) {
		this.numberOfShares = numberOfShares;
	}

	public String getTraderName() {
		return traderName;
	}

	public void setTraderName(String traderName) {
		this.traderName = traderName;
	}

	public Double getAvgPricePerShare() {
		return avgPricePerShare;
	}

	public void setAvgPricePerShare(Double avgPricePerShare) {
		this.avgPricePerShare = avgPricePerShare;
	}

	public Double getMarketValue() {
		return marketValue;
	}

	public void setMarketValue(Double marketValue) {
		this.marketValue = marketValue;
	}

	public Long getTraderId() {
		return traderId;
	}

	public void setTraderId(Long traderId) {
		this.traderId = traderId;
	}

	public List<StockTransactionDTO> getStockTransaction() {
		return stockTransaction;
	}

	public void setStockTransaction(List<StockTransactionDTO> stockTransaction) {
		this.stockTransaction = stockTransaction;
	}

	public String getStockSymbol() {
		return stockSymbol;
	}

	public void setStockSymbol(String stockSymbol) {
		this.stockSymbol = stockSymbol;
	}

}
