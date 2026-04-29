package com.nagarro.nagp.trading.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * @author laxmanthagan
 *
 */
@Entity
@Table(name = "STOCK_TRANSACTIONS")
public class StockTransaction {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long stockTransactionId;
	@Column
	private Date transactionDate;
	@Column
	private Double numberOfShare;
	@ManyToOne
	@JoinColumn(name = "stockId", nullable = false)
	private Stock stock;
	@Column
	private Double pricePerShare;
	@Column
	private String transactionType;

	public Long getStockTransactionId() {
		return stockTransactionId;
	}

	public void setStockTransactionId(Long stockTransactionId) {
		this.stockTransactionId = stockTransactionId;
	}

	public Date getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}

	public Double getNumberOfShare() {
		return numberOfShare;
	}

	public void setNumberOfShare(Double numberOfShare) {
		this.numberOfShare = numberOfShare;
	}

	public Stock getStock() {
		return stock;
	}

	public void setStock(Stock stock) {
		this.stock = stock;
	}

	public Double getPricePerShare() {
		return pricePerShare;
	}

	public void setPricePerShare(Double pricePerShare) {
		this.pricePerShare = pricePerShare;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

}
