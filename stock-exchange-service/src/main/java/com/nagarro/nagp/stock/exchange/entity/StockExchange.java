package com.nagarro.nagp.stock.exchange.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author laxmanthagan
 *
 */
@Entity
@Table(name = "STOCK_EXCHANGE")
public class StockExchange {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long stockExchangeId;

	public Long getStockExchangeId() {
		return stockExchangeId;
	}

	public void setStockExchangeId(Long stockExchangeId) {
		this.stockExchangeId = stockExchangeId;
	}
}
