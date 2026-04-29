package com.nagarro.nagp.stock.exchange.dto.response;

/**
 * @author laxmanthagan
 *
 */
public class StockExchangeBuySellResponseDTO {
	private String stockName;
	private String stockSymbol;
	private Double numberOfShares;
	private Double pricePershare;
	private String remarks;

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

	public Double getPricePershare() {
		return pricePershare;
	}

	public void setPricePershare(Double pricePershare) {
		this.pricePershare = pricePershare;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
}
