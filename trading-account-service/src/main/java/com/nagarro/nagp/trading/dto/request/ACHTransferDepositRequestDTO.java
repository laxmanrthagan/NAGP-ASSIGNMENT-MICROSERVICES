package com.nagarro.nagp.trading.dto.request;

/**
 * @author laxmanthagan
 *
 */
public class ACHTransferDepositRequestDTO {
	private Long bankAccountNumber;
	private Double amountToDeposit;
	private String accountHolderName;
	private String bankName;

	public Long getBankAccountNumber() {
		return bankAccountNumber;
	}

	public void setBankAccountNumber(Long bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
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

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

}
