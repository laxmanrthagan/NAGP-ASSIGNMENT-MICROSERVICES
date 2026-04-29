package com.nagarro.nagp.stock.exchange.dto.response;

/**
 * @author laxmanthagan
 *
 */
public class StockExchangeDTO {
	private String stockName;
	private String stockSymbol;
	private Double pricePerShare;
	private String change;
	private String percentageChange;
	private Integer volume;

	public StockExchangeDTO() {

	}

	public StockExchangeDTO(String stockName, String stockSymbol, Double pricePerShare, String change,
			String percentageChange, Integer volume) {
		this.stockName = stockName;
		this.stockSymbol = stockName;
		this.pricePerShare = pricePerShare;
		this.change = change;
		this.percentageChange = percentageChange;
		this.volume = volume;
	}

	public String getStockName() {
		return stockName;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
	}

	public String getStockSymbol() {
		return stockSymbol;
	}

	public void setStockSymbol(String stockSymbol) {
		this.stockSymbol = stockSymbol;
	}

	public Double getPricePerShare() {
		return pricePerShare;
	}

	public void setPricePerShare(Double pricePerShare) {
		this.pricePerShare = pricePerShare;
	}

	public String getChange() {
		return change;
	}

	public void setChange(String change) {
		this.change = change;
	}

	public String getPercentageChange() {
		return percentageChange;
	}

	public void setPercentageChange(String percentageChange) {
		this.percentageChange = percentageChange;
	}

	public Integer getVolume() {
		return volume;
	}

	public void setVolume(Integer volume) {
		this.volume = volume;
	}

}
