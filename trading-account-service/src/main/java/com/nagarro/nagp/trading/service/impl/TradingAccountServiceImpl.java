package com.nagarro.nagp.trading.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nagarro.nagp.trading.dto.request.DepositRequestDTO;
import com.nagarro.nagp.trading.dto.request.StockRequestDTO;
import com.nagarro.nagp.trading.dto.request.WithdrawRequestDTO;
import com.nagarro.nagp.trading.dto.response.AccountDTO;
import com.nagarro.nagp.trading.dto.response.StockDTO;
import com.nagarro.nagp.trading.entity.Account;
import com.nagarro.nagp.trading.entity.Stock;
import com.nagarro.nagp.trading.entity.StockTransaction;
import com.nagarro.nagp.trading.entity.Trader;
import com.nagarro.nagp.trading.entity.Transaction;
import com.nagarro.nagp.trading.exception.TradingAccountException;
import com.nagarro.nagp.trading.repositories.AccountRepository;
import com.nagarro.nagp.trading.repositories.StockRepository;
import com.nagarro.nagp.trading.repositories.StockTransactionRepository;
import com.nagarro.nagp.trading.repositories.TransactionRepository;
import com.nagarro.nagp.trading.service.TradingAccountService;
import com.nagarro.nagp.trading.transformers.AccountEntityToDTOTransformer;
import com.nagarro.nagp.trading.transformers.StockEntityToDTOTransformer;

/**
 * @author laxmanthagan
 *
 */
@Service
public class TradingAccountServiceImpl implements TradingAccountService {

	@Autowired
	AccountRepository accountRepository;

	@Autowired
	TransactionRepository transactionRepository;

	@Autowired
	AccountEntityToDTOTransformer accountEntityToDTOTransformer;

	@Autowired
	StockRepository stockRepository;

	@Autowired
	StockTransactionRepository stockTransactionRepository;

	@Autowired
	StockEntityToDTOTransformer stockEntityToDTOTransformer;

	@Override
	public List<AccountDTO> getTradingAccountList() {
		return this.accountRepository.findAll().stream().map(account -> accountEntityToDTOTransformer.apply(account))
				.collect(Collectors.toList());
	}

	@Override
	public AccountDTO depositFundFromBank(DepositRequestDTO depositRequestDTO) {
		Optional<Account> accountOptinal = this.accountRepository
				.findByTradingAccountNumber(depositRequestDTO.getTradingAccountNumber());
		if (accountOptinal.isPresent()) {
			Account account = accountOptinal.get();
			if (account.getTrader().getTraderName().equalsIgnoreCase(depositRequestDTO.getAccountHolderName())) {
				account.setBalanceAmount(account.getBalanceAmount() + depositRequestDTO.getAmountToDeposit());
				Transaction transaction = new Transaction();
				transaction.setAccount(account);
				transaction.setTransactionAmount(depositRequestDTO.getAmountToDeposit());
				transaction.setTransactionDate(new Date());
				transaction.setTransactionType(depositRequestDTO.getTransactionType());
				transactionRepository.save(transaction);
				return accountEntityToDTOTransformer.apply(accountRepository.save(account));
			} else {
				throw new TradingAccountException("Trader name not matched.");
			}
		} else {
			throw new TradingAccountException("Trading account number not exist.");
		}
	}

	@Override
	public AccountDTO withdrawFundFromAccount(WithdrawRequestDTO withdrawRequestDTO) {
		Optional<Account> accountOptinal = this.accountRepository
				.findByTradingAccountNumber(withdrawRequestDTO.getTradingAccountNumber());
		if (accountOptinal.isPresent()) {
			Account account = accountOptinal.get();
			if (account.getTrader().getTraderName().equalsIgnoreCase(withdrawRequestDTO.getAccountHolderName())) {
				if (account.getBalanceAmount() >= withdrawRequestDTO.getAmountToWithdraw()) {
					account.setBalanceAmount(account.getBalanceAmount() - withdrawRequestDTO.getAmountToWithdraw());
					Transaction transaction = new Transaction();
					transaction.setAccount(account);
					transaction.setTransactionAmount(withdrawRequestDTO.getAmountToWithdraw());
					transaction.setTransactionDate(new Date());
					transaction.setTransactionType(withdrawRequestDTO.getTransactionType());
					transactionRepository.save(transaction);
					return accountEntityToDTOTransformer.apply(accountRepository.save(account));
				} else {
					throw new TradingAccountException("Not sufficient balance to withdraw.");
				}
			} else {
				throw new TradingAccountException("Trader name not matched.");
			}
		} else {
			throw new TradingAccountException("Trading account number not exist.");
		}
	}

	@Override
	public StockDTO stockBuy(StockRequestDTO stockRequestDTO) {
		Optional<Stock> stockOptinal = this.stockRepository.findByStockSymbol(stockRequestDTO.getStockSymbol());
		if (stockOptinal.isPresent()) {
			Stock stock = stockOptinal.get();
			Double totalShares = stock.getNumberOfShares() + stockRequestDTO.getNumberOfShares();
			Double marketValue = stock.getMarketValue()
					+ stockRequestDTO.getNumberOfShares() * stockRequestDTO.getPricePerShare();
			Double avgPricePerShare = marketValue / totalShares;
			stock.setAvgPricePerShare(avgPricePerShare);
			stock.setMarketValue(marketValue);
			stock.setNumberOfShares(totalShares);
			StockTransaction stockTransaction = new StockTransaction();
			stockTransaction.setNumberOfShare(stockRequestDTO.getNumberOfShares());
			stockTransaction.setPricePerShare(stockRequestDTO.getPricePerShare());
			stockTransaction.setStock(stock);
			stockTransaction.setTransactionDate(new Date());
			stockTransaction.setTransactionType("STOCK BUY");
			stockTransactionRepository.save(stockTransaction);
			WithdrawRequestDTO withdrawRequestDTO = new WithdrawRequestDTO();
			withdrawRequestDTO.setAccountHolderName(stock.getTrader().getTraderName());
			withdrawRequestDTO.setTransactionType("DEBIT-STOCK BUY");
			withdrawRequestDTO
					.setAmountToWithdraw(stockRequestDTO.getNumberOfShares() * stockRequestDTO.getPricePerShare());
			Trader trader = new Trader();
			trader.setTraderId(stockRequestDTO.getTraderId());
			withdrawRequestDTO
					.setTradingAccountNumber(accountRepository.findByTrader(trader).get(0).getTradingAccountNumber());
			withdrawFundFromAccount(withdrawRequestDTO);
			return stockEntityToDTOTransformer.apply(stockRepository.save(stock));
		} else {
			throw new TradingAccountException("Trading account number not exist.");
		}
	}

	@Override
	public StockDTO stockSell(StockRequestDTO stockSellRequestDTO) {
		Optional<Stock> stockOptinal = this.stockRepository.findByStockSymbol(stockSellRequestDTO.getStockSymbol());
		if (stockOptinal.isPresent()) {
			Stock stock = stockOptinal.get();
			if (stock.getNumberOfShares() > stockSellRequestDTO.getNumberOfShares()) {
				Double totalShares = stock.getNumberOfShares() - stockSellRequestDTO.getNumberOfShares();
				Double marketValue = stock.getMarketValue()
						- stockSellRequestDTO.getNumberOfShares() * stockSellRequestDTO.getPricePerShare();
				Double avgPricePerShare = marketValue / totalShares;
				stock.setAvgPricePerShare(avgPricePerShare);
				stock.setMarketValue(marketValue);
				stock.setNumberOfShares(totalShares);
				StockTransaction stockTransaction = new StockTransaction();
				stockTransaction.setNumberOfShare(stockSellRequestDTO.getNumberOfShares());
				stockTransaction.setPricePerShare(stockSellRequestDTO.getPricePerShare());
				stockTransaction.setStock(stock);
				stockTransaction.setTransactionDate(new Date());
				stockTransaction.setTransactionType("STOCK SELL");
				stockTransactionRepository.save(stockTransaction);
				DepositRequestDTO depositRequestDTO = new DepositRequestDTO();
				depositRequestDTO.setAccountHolderName(stock.getTrader().getTraderName());
				depositRequestDTO.setTransactionType("CREDIT-STOCK SELL");
				depositRequestDTO.setAmountToDeposit(
						stockSellRequestDTO.getNumberOfShares() * stockSellRequestDTO.getPricePerShare());
				Trader trader = new Trader();
				trader.setTraderId(stockSellRequestDTO.getTraderId());
				depositRequestDTO.setTradingAccountNumber(
						accountRepository.findByTrader(trader).get(0).getTradingAccountNumber());
				depositFundFromBank(depositRequestDTO);
				return stockEntityToDTOTransformer.apply(stockRepository.save(stock));
			} else {
				throw new TradingAccountException("Not sufficient share to sell.");
			}
		} else {
			throw new TradingAccountException("Trading account number not exist.");
		}
	}

	@Override
	public List<StockDTO> getTradingStockList() {
		return stockRepository.findAll().stream().map(stock -> stockEntityToDTOTransformer.apply(stock))
				.collect(Collectors.toList());
	}

}
