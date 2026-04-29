package com.nagarro.nagp.trading.entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 * @author laxmanthagan
 *
 */
@Entity
@Table(name = "STOCKS")
public class Stock {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long stockId;
	@Column
	private String stockName;
	@Column
	private String stockSymbol;
	@Column
	private Double numberOfShares;
	@ManyToOne
	private Trader trader;
	@Column
	private Double avgPricePerShare;
	@Column
	private Double marketValue;
	@OneToMany(mappedBy = "stock")
	private List<StockTransaction> stockTransaction;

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

	public String getStockSymbol() {
		return stockSymbol;
	}

	public void setStockSymbol(String stockSymbol) {
		this.stockSymbol = stockSymbol;
	}

	public Double getNumberOfShares() {
		return numberOfShares;
	}

	public void setNumberOfShares(Double numberOfShares) {
		this.numberOfShares = numberOfShares;
	}

	public Trader getTrader() {
		return trader;
	}

	public void setTrader(Trader trader) {
		this.trader = trader;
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

	public List<StockTransaction> getStockTransaction() {
		return stockTransaction;
	}

	public void setStockTransaction(List<StockTransaction> stockTransaction) {
		this.stockTransaction = stockTransaction;
	}

}
