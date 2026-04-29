package com.nagarro.nagp.trading.dto.response;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

/**
 * @author laxmanthagan
 *
 */
@JsonInclude(Include.NON_NULL)
public class TransactionDTO {

	private Long transactionId;
	private Date transactionDate;
	private Double transactionAmount;
	private Long tradingAccountNumber;
	private String transactionType;
	public Long getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}
	public Date getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}
	public Double getTransactionAmount() {
		return transactionAmount;
	}
	public void setTransactionAmount(Double transactionAmount) {
		this.transactionAmount = transactionAmount;
	}
	public Long getTradingAccountNumber() {
		return tradingAccountNumber;
	}
	public void setTradingAccountNumber(Long tradingAccountNumber) {
		this.tradingAccountNumber = tradingAccountNumber;
	}
	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

}
