package com.nagarro.nagp.trading.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 * @author laxmanthagan
 *
 */
@Entity
@Table(name = "ACCOUNTS")
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long tradingAccountNumber;

	@ManyToOne
	@JoinColumn(name = "traderId", nullable = false)
	private Trader trader;

	@Column
	private Double balanceAmount;

	@Column
	private String accountStatus;

	@Column
	private Date lastUpdatedTs;

	@Column
	private Date accountOpenedTs;

	@Column
	private String accountType;

	@Column
	private String remarks;

	@OneToMany(mappedBy = "account")
	private List<Transaction> transactions;

	public Account() {

	}

	public Long getTradingAccountNumber() {
		return tradingAccountNumber;
	}

	public void setTradingAccountNumber(Long tradingAccountNumber) {
		this.tradingAccountNumber = tradingAccountNumber;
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

	public List<Transaction> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<Transaction> transactions) {
		this.transactions = transactions;
	}

	public Trader getTrader() {
		return trader;
	}

	public void setTrader(Trader trader) {
		this.trader = trader;
	}

}
