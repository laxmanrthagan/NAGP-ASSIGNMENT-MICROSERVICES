package com.nagarro.nagp.bank.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nagarro.nagp.bank.dto.request.DepositRequestDTO;
import com.nagarro.nagp.bank.dto.request.RequestDTO;
import com.nagarro.nagp.bank.dto.request.WithdrawRequestDTO;
import com.nagarro.nagp.bank.dto.response.AccountDTO;
import com.nagarro.nagp.bank.service.BankAccountService;

/**
 * @author laxmanthagan
 *
 */
@RestController
@RequestMapping("bank")
public class BankAccountController {
	private static final Logger log = LoggerFactory.getLogger(BankAccountController.class);

	@Autowired
	private BankAccountService bankAccountService;

	@GetMapping("/accounts/non-secure")
	List<AccountDTO> getBankAccountListNonSecure() {
		return bankAccountService.getBankAccountList();
	}

	@GetMapping("/accounts")
	List<AccountDTO> getBankAccountListSecure() {
		return bankAccountService.getBankAccountList();
	}

	@PutMapping(path = "/account/add-update", consumes = "application/json", produces = "application/json")
	AccountDTO addOrUpdateAccount(@RequestBody RequestDTO requestDTO) {
		return bankAccountService.addOrUpdateAccount(requestDTO);
	}

	@PostMapping(path = "/account/deposit", consumes = "application/json", produces = "application/json")
	AccountDTO depositInAccount(@RequestBody DepositRequestDTO depositRequestDTO) {
		log.info("<<<===============Bank account deposit initiated==============>>>");
		return bankAccountService.depositInAccount(depositRequestDTO);
	}

	@PostMapping(path = "/account/withdraw", consumes = "application/json", produces = "application/json")
	AccountDTO withdrawFromAccount(@RequestBody WithdrawRequestDTO withdrawRequestDTO) {
		log.info("<<<===============Bank account withdrawal initiated==============>>>");
		return bankAccountService.withdrawFromAccount(withdrawRequestDTO);
	}

}
