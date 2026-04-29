package com.nagarro.nagp.trading.database.config;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nagarro.nagp.trading.entity.Account;
import com.nagarro.nagp.trading.entity.Stock;
import com.nagarro.nagp.trading.entity.StockTransaction;
import com.nagarro.nagp.trading.entity.Trader;
import com.nagarro.nagp.trading.entity.Transaction;
import com.nagarro.nagp.trading.repositories.AccountRepository;
import com.nagarro.nagp.trading.repositories.StockRepository;
import com.nagarro.nagp.trading.repositories.StockTransactionRepository;
import com.nagarro.nagp.trading.repositories.TraderRepository;
import com.nagarro.nagp.trading.repositories.TransactionRepository;

/**
 * @author laxmanthagan
 *
 */
@Configuration
public class LoadDatabase {
	private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

	@Bean
	CommandLineRunner initDatabase(TraderRepository traderRepository, AccountRepository accountRepository,
			StockRepository stockRepository, StockTransactionRepository stockTransactionRepository,
			TransactionRepository transactionRepository) {
		return args -> {
			Trader trader = new Trader();
			trader.setTraderName("Laxman Thagan");
			trader.setTraderEmail("Laxman Thagan");
			trader.setPassword("nagarro");
			trader.setUserName("laxmanrthagan");
			trader.setTraderAddress("7873 Echo Springs Rd");
			trader.setPassword("sshjsdjhs");
			trader = traderRepository.save(trader);

			Account account = new Account();
			account.setAccountOpenedTs(new Date());
			account.setAccountStatus("ACTIVE");
			account.setAccountType("TRADING");
			account.setBalanceAmount(200.0d);
			account.setLastUpdatedTs(new Date());
			account.setTrader(trader);
			account = accountRepository.save(account);

			Transaction transaction = new Transaction();
			transaction.setAccount(account);
			transaction.setTransactionAmount(200.0d);
			transaction.setTransactionDate(new Date());
			transaction.setTransactionType("DEPOSITED FROM BANK");
			log.info("Preloading " + transactionRepository.save(transaction));

			Stock stock = new Stock();
			stock.setStockName("Apple");
			stock.setNumberOfShares(10.0d);
			stock.setTrader(trader);
			stock.setAvgPricePerShare(10.0d);
			stock.setMarketValue(100.0d);
			stock.setStockSymbol("APPL");
			stock = stockRepository.save(stock);

			StockTransaction stockTransaction = new StockTransaction();
			stockTransaction.setNumberOfShare(10.0d);
			stockTransaction.setPricePerShare(10.0d);
			stockTransaction.setStock(stock);
			stockTransaction.setTransactionDate(new Date());
			stockTransaction.setTransactionType("STOCK BUY");
			log.info("Preloading " + stockTransactionRepository.save(stockTransaction));
		};
	}
}
