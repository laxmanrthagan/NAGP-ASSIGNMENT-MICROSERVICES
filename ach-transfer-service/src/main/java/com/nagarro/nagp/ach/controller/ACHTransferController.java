package com.nagarro.nagp.ach.controller;

import java.net.URI;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.circuitbreaker.CircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.nagarro.nagp.ach.constants.ApplicationConstants;
import com.nagarro.nagp.ach.dto.request.ACHTransferDepositRequestDTO;
import com.nagarro.nagp.ach.dto.request.ACHTransferWithdrawalRequestDTO;
import com.nagarro.nagp.ach.dto.request.DepositRequestDTO;
import com.nagarro.nagp.ach.dto.request.NotificationDTO;
import com.nagarro.nagp.ach.dto.request.WithdrawRequestDTO;
import com.nagarro.nagp.ach.dto.response.AccountDTO;
import com.nagarro.nagp.ach.exception.ACHTransferException;

/**
 * @author laxmanthagan
 *
 */
@RestController
@RequestMapping("ach-transfer")
public class ACHTransferController {

	private static final Logger log = LoggerFactory.getLogger(ACHTransferController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	private DiscoveryClient discoveryClient;

	@Autowired
	private CircuitBreakerFactory<?, ?> circuitBreakerFactory;

	@PostMapping(path = "/bank/deposit", consumes = "application/json", produces = "application/json")
	String bankDeposit(@RequestBody ACHTransferDepositRequestDTO achTransferDepositRequestDTO) {
		log.info("<<<================Bank deposit initiated==============>>>");
		CircuitBreaker circuitBreaker = circuitBreakerFactory.create("circuitbreaker");
		circuitBreaker.run(() -> {
			List<ServiceInstance> bankAccountService = discoveryClient.getInstances("BANK-ACCOUNT-SERVICE");
			URI currencyUri = bankAccountService.get(0).getUri();
			DepositRequestDTO depositRequestDTO = new DepositRequestDTO();
			depositRequestDTO.setAccountHolderName(achTransferDepositRequestDTO.getAccountHolderName());
			depositRequestDTO.setAccountNumber(achTransferDepositRequestDTO.getBankAccountNumber());
			depositRequestDTO.setAmountToDeposit(achTransferDepositRequestDTO.getAmountToDeposit());
			return restTemplate.postForEntity(currencyUri + "/bank/account/deposit", depositRequestDTO,
					AccountDTO.class);
		}, throwable -> {
			throw new ACHTransferException("Unable to process bank deposit request, Please try again later.");
		});
		this.sendEmail("BANK DEPOSIT");
		return ApplicationConstants.SUCCESS;
	}

	@PostMapping(path = "/bank/withdraw", consumes = "application/json", produces = "application/json")
	String bankDeposit(@RequestBody ACHTransferWithdrawalRequestDTO achTransferWithdrawalRequestDTO) {
		log.info("<<<================Bank withdrawal initiated==============>>>");
		CircuitBreaker circuitBreaker = circuitBreakerFactory.create("circuitbreaker");
		circuitBreaker.run(() -> {
			List<ServiceInstance> bankAccountService = discoveryClient.getInstances("BANK-ACCOUNT-SERVICE");
			URI currencyUri = bankAccountService.get(0).getUri();
			WithdrawRequestDTO withdrawRequestDTO = new WithdrawRequestDTO();
			withdrawRequestDTO.setAccountHolderName(achTransferWithdrawalRequestDTO.getAccountHolderName());
			withdrawRequestDTO.setAccountNumber(achTransferWithdrawalRequestDTO.getBankAccountNumber());
			withdrawRequestDTO.setAmountToWithdraw(achTransferWithdrawalRequestDTO.getAmountToWithdraw());
			return restTemplate.postForEntity(currencyUri + "/bank/account/withdraw", withdrawRequestDTO,
					AccountDTO.class);
		}, throwable -> {
			throw new ACHTransferException("Unable to process bank withdraw request, Please try again later.");
		});
		this.sendEmail("BANK WITHDRAWAL");
		return ApplicationConstants.SUCCESS;
	}

	private void sendEmail(String notificationType) {
		log.info("<<<================Sending email notification initiated==============>>>");
		NotificationDTO notificationDTO = new NotificationDTO();
		notificationDTO.setNotificationType(notificationType);
		List<ServiceInstance> notificationService = discoveryClient.getInstances("NOTIFICATION-SERVICE");
		URI currencyUri = notificationService.get(0).getUri();
		this.restTemplate.postForEntity(currencyUri + "/notification/sendEmail", notificationDTO,
				NotificationDTO.class);
	}
}
