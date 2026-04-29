package com.nagarro.nagp.trading.dto.response;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

/**
 * @author laxmanthagan
 *
 */
@JsonInclude(Include.NON_NULL)
public class AccountDTO {

	private Long tradingAccountNumber;
	private String traderName;
	private Double balanceAmount;
	private String accountStatus;
	private Date lastUpdatedTs;
	private Date accountOpenedTs;
	private String accountType;
	private String remarks;
	private List<TransactionDTO> transactions;
	public Long getTradingAccountNumber() {
		return tradingAccountNumber;
	}
	public void setTradingAccountNumber(Long tradingAccountNumber) {
		this.tradingAccountNumber = tradingAccountNumber;
	}
	public String getTraderName() {
		return traderName;
	}
	public void setTraderName(String traderName) {
		this.traderName = traderName;
	}
	public Double getBalanceAmount() {
		return balanceAmount;
	}
	public void setBalanceAmount(Double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}
	public String getAccountStatus() {
		return accountStatus;
	}
	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}
	public Date getLastUpdatedTs() {
		return lastUpdatedTs;
	}
	public void setLastUpdatedTs(Date lastUpdatedTs) {
		this.lastUpdatedTs = lastUpdatedTs;
	}
	public Date getAccountOpenedTs() {
		return accountOpenedTs;
	}
	public void setAccountOpenedTs(Date accountOpenedTs) {
		this.accountOpenedTs = accountOpenedTs;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public List<TransactionDTO> getTransactions() {
		return transactions;
	}
	public void setTransactions(List<TransactionDTO> transactions) {
		this.transactions = transactions;
	}
}
