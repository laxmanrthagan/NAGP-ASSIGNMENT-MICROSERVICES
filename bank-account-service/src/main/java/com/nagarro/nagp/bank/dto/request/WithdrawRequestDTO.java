package com.nagarro.nagp.bank.dto.request;

/**
 * @author laxmanthagan
 *
 */
public class WithdrawRequestDTO {
	private Long accountNumber;
	private Double amountToWithdraw;
	private String accountHolderName;
	
	public Long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}
	public Double getAmountToWithdraw() {
		return amountToWithdraw;
	}
	public void setAmountToWithdraw(Double amountToWithdraw) {
		this.amountToWithdraw = amountToWithdraw;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

}
