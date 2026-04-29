package com.nagarro.nagp.trading.dto.request;

/**
 * @author laxmanthagan
 *
 */
public class ACHTransferWithdrawalRequestDTO {
	private Long bankAccountNumber;
	private Double amountToWithdraw;
	private String accountHolderName;
	private String bankName;

	public Long getBankAccountNumber() {
		return bankAccountNumber;
	}

	public void setBankAccountNumber(Long bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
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

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

}
