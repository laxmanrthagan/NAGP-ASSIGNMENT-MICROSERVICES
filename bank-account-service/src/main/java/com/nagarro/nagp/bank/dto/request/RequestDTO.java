package com.nagarro.nagp.bank.dto.request;

import java.util.Date;

import com.nagarro.nagp.bank.dto.response.CustomerDTO;

/**
 * @author laxmanthagan
 *
 */
public class RequestDTO {
	private Long accountNumber;
	private CustomerDTO customer;
	private Double balanceAmount;
	private String accountStatus;
	private Date lastUpdatedTs;
	private Date accountOpenedTs;
	private String accountType;
	private String remarks;

	public Long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public CustomerDTO getCustomer() {
		return customer;
	}

	public void setCustomer(CustomerDTO customer) {
		this.customer = customer;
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

}
