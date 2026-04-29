package com.nagarro.nagp.bank.dto.request;

/**
 * @author laxmanthagan
 *
 */
public class DepositRequestDTO {
	private Long accountNumber;
	private Double amountToDeposit;
	private String accountHolderName;
	
	public Long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}
	public Double getAmountToDeposit() {
		return amountToDeposit;
	}
	public void setAmountToDeposit(Double amountToDeposit) {
		this.amountToDeposit = amountToDeposit;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

}
