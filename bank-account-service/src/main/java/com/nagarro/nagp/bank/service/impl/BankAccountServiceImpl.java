package com.nagarro.nagp.bank.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nagarro.nagp.bank.dto.request.DepositRequestDTO;
import com.nagarro.nagp.bank.dto.request.RequestDTO;
import com.nagarro.nagp.bank.dto.request.WithdrawRequestDTO;
import com.nagarro.nagp.bank.dto.response.AccountDTO;
import com.nagarro.nagp.bank.entity.Account;
import com.nagarro.nagp.bank.entity.Customer;
import com.nagarro.nagp.bank.entity.Transaction;
import com.nagarro.nagp.bank.exception.BankAccountException;
import com.nagarro.nagp.bank.repositories.AccountRepository;
import com.nagarro.nagp.bank.repositories.TransactionRepository;
import com.nagarro.nagp.bank.service.BankAccountService;
import com.nagarro.nagp.bank.transformers.AccountDTOToEntityTransformer;
import com.nagarro.nagp.bank.transformers.AccountEntityToDTOTransformer;

/**
 * @author laxmanthagan
 *
 */
@Service
public class BankAccountServiceImpl implements BankAccountService {

	@Autowired
	AccountRepository bankAccountRepository;
	
	@Autowired
	TransactionRepository transactionRepository;

	@Autowired
	AccountEntityToDTOTransformer accountEntityToDTOTransformer;

	@Autowired
	AccountDTOToEntityTransformer accountDTOToEntityTransformer;

	@Override
	public List<AccountDTO> getBankAccountList() {
		return this.bankAccountRepository.findAll().stream()
				.map(account -> accountEntityToDTOTransformer.apply(account)).collect(Collectors.toList());
	}

	@Override
	public AccountDTO addOrUpdateAccount(RequestDTO requestDTO) {
		Account account = new Account();
		account.setAccountNumber(requestDTO.getAccountNumber());
		account.setAccountOpenedTs(
				null != requestDTO.getAccountNumber() ? requestDTO.getAccountOpenedTs() : new Date());
		account.setAccountStatus(requestDTO.getAccountStatus());
		account.setAccountType(requestDTO.getAccountType());
		account.setBalanceAmount(requestDTO.getBalanceAmount());
		Customer customer = new Customer();
		customer.setCustomerId(requestDTO.getCustomer().getCustomerId());
		account.setCustomer(customer);
		account.setLastUpdatedTs(new Date());
		account.setRemarks(null);
		return accountEntityToDTOTransformer.apply(bankAccountRepository.save(account));
	}

	@Override
	public AccountDTO depositInAccount(DepositRequestDTO depositRequestDTO) {
		Optional<Account> accountOptinal = this.bankAccountRepository.findByAccountNumber(depositRequestDTO.getAccountNumber());
		if(accountOptinal.isPresent()) {
			Account account = accountOptinal.get();
			if(account.getCustomer().getCustomerName().equalsIgnoreCase(depositRequestDTO.getAccountHolderName())) {
				account.setBalanceAmount(account.getBalanceAmount()+depositRequestDTO.getAmountToDeposit());
				Transaction transaction = new Transaction();
				transaction.setAccount(account);
				transaction.setTransactionAmount(depositRequestDTO.getAmountToDeposit());
				transaction.setTransactionDate(new Date());
				transaction.setTransactionType("DEPOSIT");
				transactionRepository.save(transaction);
				return accountEntityToDTOTransformer.apply(bankAccountRepository.save(account));
			} else {
				throw new BankAccountException("Customer name not matched.");
			}
		} else {
			throw new BankAccountException("Account number not exist.");
		}
		
	}

	@Override
	public AccountDTO withdrawFromAccount(WithdrawRequestDTO withdrawRequestDTO) {
		Optional<Account> accountOptinal = this.bankAccountRepository.findByAccountNumber(withdrawRequestDTO.getAccountNumber());
		if(accountOptinal.isPresent()) {
			Account account = accountOptinal.get();
			if(account.getCustomer().getCustomerName().equalsIgnoreCase(withdrawRequestDTO.getAccountHolderName())) {
				if(account.getBalanceAmount()>= withdrawRequestDTO.getAmountToWithdraw()) {
					account.setBalanceAmount(account.getBalanceAmount()- withdrawRequestDTO.getAmountToWithdraw());
					Transaction transaction = new Transaction();
					transaction.setAccount(account);
					transaction.setTransactionAmount(withdrawRequestDTO.getAmountToWithdraw());
					transaction.setTransactionDate(new Date());
					transaction.setTransactionType("WITHDRAW");
					transactionRepository.save(transaction);
					return accountEntityToDTOTransformer.apply(bankAccountRepository.save(account));
				} else {
					throw new BankAccountException("Not sufficient balance to withdraw.");
				}
			} else {
				throw new BankAccountException("Customer name not matched.");
			}
		} else {
			throw new BankAccountException("Account number not exist.");
		}
	}
}
