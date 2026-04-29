package com.nagarro.nagp.trading.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.circuitbreaker.CircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.nagarro.nagp.trading.dto.request.ACHTransferDepositRequestDTO;
import com.nagarro.nagp.trading.dto.request.ACHTransferWithdrawalRequestDTO;
import com.nagarro.nagp.trading.dto.request.DepositRequestDTO;
import com.nagarro.nagp.trading.dto.request.NotificationDTO;
import com.nagarro.nagp.trading.dto.request.StockBuySellRequestDTO;
import com.nagarro.nagp.trading.dto.request.StockExchangeBuySellRequestDTO;
import com.nagarro.nagp.trading.dto.request.StockRequestDTO;
import com.nagarro.nagp.trading.dto.request.WithdrawRequestDTO;
import com.nagarro.nagp.trading.dto.response.AccountDTO;
import com.nagarro.nagp.trading.dto.response.StockDTO;
import com.nagarro.nagp.trading.dto.response.StockExchangeBuySellResponseDTO;
import com.nagarro.nagp.trading.exception.TradingAccountException;
import com.nagarro.nagp.trading.service.TradingAccountService;

/**
 * @author laxmanthagan
 *
 */
@RestController
@RequestMapping("trading")
public class TradingAccountController {
	@Autowired
	RestTemplate restTemplate;

	@Autowired
	private DiscoveryClient discoveryClient;

	@Autowired
	private CircuitBreakerFactory<?, ?> circuitBreakerFactory;

	@Autowired
	TradingAccountService tradingAccountService;

	@GetMapping("/accounts/non-secure")
	public List<AccountDTO> getTradingAccountListNonSecure() {
		return tradingAccountService.getTradingAccountList();
	}

	@GetMapping("/accounts")
	public List<AccountDTO> getTradingAccountListSecure() {
		return tradingAccountService.getTradingAccountList();
	}

	@GetMapping("/stocks/non-secure")
	public List<StockDTO> getTradingStocksListNonSecure() {
		return tradingAccountService.getTradingStockList();
	}

	@GetMapping("/stocks")
	public List<StockDTO> getTradingStocksListSecure() {
		return tradingAccountService.getTradingStockList();
	}

	@PostMapping(path = "/account/deposit", consumes = "application/json", produces = "application/json")
	public AccountDTO depositFunds(@RequestBody DepositRequestDTO depositRequestDTO) {
		CircuitBreaker circuitBreaker = circuitBreakerFactory.create("circuitbreaker");
		circuitBreaker.run(() -> {
			List<ServiceInstance> achTransferService = discoveryClient.getInstances("ACH-TRANSFER-SERVICE");
			URI currencyUri = achTransferService.get(0).getUri();
			ACHTransferWithdrawalRequestDTO achTransferWithdrawalRequestDTO = new ACHTransferWithdrawalRequestDTO();
			achTransferWithdrawalRequestDTO.setAccountHolderName(depositRequestDTO.getAccountHolderName());
			achTransferWithdrawalRequestDTO.setAmountToWithdraw(depositRequestDTO.getAmountToDeposit());
			achTransferWithdrawalRequestDTO.setBankAccountNumber(depositRequestDTO.getWithdrawalBankAccountNumber());
			return restTemplate.postForEntity(currencyUri + "/ach-transfer/bank/withdraw",
					achTransferWithdrawalRequestDTO, String.class);
		}, throwable -> {
			throw new TradingAccountException("Failed to withdraw money from bank");
		});
		depositRequestDTO.setTransactionType("DEPOSITED FROM BANK");
		sendEmail(depositRequestDTO.getTransactionType());
		return tradingAccountService.depositFundFromBank(depositRequestDTO);
	}

	@PostMapping(path = "/account/withdraw", consumes = "application/json", produces = "application/json")
	public AccountDTO withdrawFunds(@RequestBody WithdrawRequestDTO withdrawRequestDTO) {
		CircuitBreaker circuitBreaker = circuitBreakerFactory.create("circuitbreaker");
		circuitBreaker.run(() -> {
			List<ServiceInstance> achTransferService = discoveryClient.getInstances("ACH-TRANSFER-SERVICE");
			URI currencyUri = achTransferService.get(0).getUri();
			ACHTransferDepositRequestDTO achTransferDepositRequestDTO = new ACHTransferDepositRequestDTO();
			achTransferDepositRequestDTO.setAccountHolderName(withdrawRequestDTO.getAccountHolderName());
			achTransferDepositRequestDTO.setAmountToDeposit(withdrawRequestDTO.getAmountToWithdraw());
			achTransferDepositRequestDTO.setBankAccountNumber(withdrawRequestDTO.getDepositedBankAccountNumber());
			return restTemplate.postForEntity(currencyUri + "/ach-transfer/bank/deposit", achTransferDepositRequestDTO,
					String.class);
		}, throwable -> {
			throw new TradingAccountException("Failed to deposit money from bank");
		});
		withdrawRequestDTO.setTransactionType("TRANSFERRED TO BANK");
		sendEmail(withdrawRequestDTO.getTransactionType());
		return tradingAccountService.withdrawFundFromAccount(withdrawRequestDTO);
	}

	@PostMapping(path = "/stock/buy", consumes = "application/json", produces = "application/json")
	public StockDTO stockBuy(@RequestBody StockBuySellRequestDTO stockBuySellRequestDTO) {
		CircuitBreaker circuitBreaker = circuitBreakerFactory.create("circuitbreaker");
		ResponseEntity<StockExchangeBuySellResponseDTO> result = circuitBreaker.run(() -> {
			List<ServiceInstance> stockExchangeService = discoveryClient.getInstances("STOCK-EXCHANGE-SERVICE");
			URI currencyUri = stockExchangeService.get(0).getUri();
			return restTemplate.postForEntity(currencyUri + "/stock-exchange/stock/buy",
					getStockExchangeRequest(stockBuySellRequestDTO), StockExchangeBuySellResponseDTO.class);
		}, throwable -> {
			throw new TradingAccountException("Stock Buy Failed");
		});
		this.sendEmail("STOCK BUY");
		return tradingAccountService.stockBuy(stockRequest(stockBuySellRequestDTO, result.getBody()));
	}

	private StockExchangeBuySellRequestDTO getStockExchangeRequest(StockBuySellRequestDTO stockBuySellRequestDTO) {
		StockExchangeBuySellRequestDTO stockExchangeBuySellRequestDTO = new StockExchangeBuySellRequestDTO();
		stockExchangeBuySellRequestDTO.setNumberOfShares(stockBuySellRequestDTO.getNumberOfShares());
		stockExchangeBuySellRequestDTO.setStockName(stockBuySellRequestDTO.getStockName());
		stockExchangeBuySellRequestDTO.setStockSymbol(stockBuySellRequestDTO.getStockSymbol());
		return stockExchangeBuySellRequestDTO;
	}

	@PostMapping(path = "/stock/sell", consumes = "application/json", produces = "application/json")
	@ResponseBody
	public StockDTO stockSell(@RequestBody StockBuySellRequestDTO stockBuySellRequestDTO) {
		CircuitBreaker circuitBreaker = circuitBreakerFactory.create("circuitbreaker");
		StockExchangeBuySellResponseDTO result = circuitBreaker.run(() -> {
			List<ServiceInstance> stockExchangeService = discoveryClient.getInstances("STOCK-EXCHANGE-SERVICE");
			URI currencyUri = stockExchangeService.get(0).getUri();
			return restTemplate
					.postForEntity(currencyUri + "/stock-exchange/stock/sell",
							getStockExchangeRequest(stockBuySellRequestDTO), StockExchangeBuySellResponseDTO.class)
					.getBody();
		}, throwable -> {
			throw new TradingAccountException("Stock Sell Failed");
		});
		this.sendEmail("STOCK SELL");
		return tradingAccountService.stockSell(stockRequest(stockBuySellRequestDTO, result));
	}

	private StockRequestDTO stockRequest(StockBuySellRequestDTO stockBuySellRequestDTO,
			StockExchangeBuySellResponseDTO result) {
		StockRequestDTO stockRequestDTO = new StockRequestDTO();
		stockRequestDTO.setPricePerShare(result.getPricePershare());
		stockRequestDTO.setNumberOfShares(result.getNumberOfShares());
		stockRequestDTO.setStockName(result.getStockName());
		stockRequestDTO.setStockSymbol(result.getStockSymbol());
		stockRequestDTO.setTraderId(stockBuySellRequestDTO.getTraderId());
		return stockRequestDTO;
	}

	private void sendEmail(String notificationType) {
		NotificationDTO notificationDTO = new NotificationDTO();
		notificationDTO.setNotificationType(notificationType);
		List<ServiceInstance> notificationService = discoveryClient.getInstances("NOTIFICATION-SERVICE");
		URI currencyUri = notificationService.get(0).getUri();
		restTemplate.postForEntity(currencyUri + "/notification/sendEmail", notificationDTO, NotificationDTO.class);
	}
}
