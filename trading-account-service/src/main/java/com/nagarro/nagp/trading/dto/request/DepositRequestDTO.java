package com.nagarro.nagp.trading.dto.request;

/**
 * @author laxmanthagan
 *
 */
public class DepositRequestDTO {
	private Long tradingAccountNumber;
	private Double amountToDeposit;
	private String accountHolderName;
	private String transactionType;
	private Long withdrawalBankAccountNumber;
	private String nameInBankAccount;
	
	public Long getTradingAccountNumber() {
		return tradingAccountNumber;
	}

	public void setTradingAccountNumber(Long tradingAccountNumber) {
		this.tradingAccountNumber = tradingAccountNumber;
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

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public Long getWithdrawalBankAccountNumber() {
		return withdrawalBankAccountNumber;
	}

	public void setWithdrawalBankAccountNumber(Long withdrawalBankAccountNumber) {
		this.withdrawalBankAccountNumber = withdrawalBankAccountNumber;
	}

	public String getNameInBankAccount() {
		return nameInBankAccount;
	}

	public void setNameInBankAccount(String nameInBankAccount) {
		this.nameInBankAccount = nameInBankAccount;
	}

}
