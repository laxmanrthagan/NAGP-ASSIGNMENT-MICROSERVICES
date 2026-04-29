package com.nagarro.nagp.trading.dto.response;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

/**
 * @author laxmanthagan
 *
 */
@JsonInclude(Include.NON_NULL)
public class StockTransactionDTO {

	private Long stockTransactionId;
	private Date transactionDate;
	private Double numberOfShare;
	private String stockName;
	private Double pricePerShare;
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

	public String getStockName() {
		return stockName;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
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
