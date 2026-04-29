package com.nagarro.nagp.stock.exchange.dto.request;

/**
 * @author laxmanthagan
 *
 */
public class StockExchangeBuySellRequestDTO {
	private String stockName;
	private String stockSymbol;
	private Double numberOfShares;

	public String getStockSymbol() {
		return stockSymbol;
	}

	public void setStockSymbol(String stockSymbol) {
		this.stockSymbol = stockSymbol;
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
}
