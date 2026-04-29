package com.nagarro.nagp.trading.dto.request;

/**
 * @author laxmanthagan
 *
 */
public class WithdrawRequestDTO {
	private Long tradingAccountNumber;
	private Double amountToWithdraw;
	private String accountHolderName;
	private String transactionType;
	private Long depositedBankAccountNumber;
	private String nameInBankAccount;

	public Long getTradingAccountNumber() {
		return tradingAccountNumber;
	}

	public void setTradingAccountNumber(Long tradingAccountNumber) {
		this.tradingAccountNumber = tradingAccountNumber;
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

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public Long getDepositedBankAccountNumber() {
		return depositedBankAccountNumber;
	}

	public void setDepositedBankAccountNumber(Long depositedBankAccountNumber) {
		this.depositedBankAccountNumber = depositedBankAccountNumber;
	}

	public String getNameInBankAccount() {
		return nameInBankAccount;
	}

	public void setNameInBankAccount(String nameInBankAccount) {
		this.nameInBankAccount = nameInBankAccount;
	}

}
