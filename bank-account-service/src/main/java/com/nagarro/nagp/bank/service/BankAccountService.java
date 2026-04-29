package com.nagarro.nagp.bank.service;

import java.util.List;

import com.nagarro.nagp.bank.dto.request.DepositRequestDTO;
import com.nagarro.nagp.bank.dto.request.RequestDTO;
import com.nagarro.nagp.bank.dto.request.WithdrawRequestDTO;
import com.nagarro.nagp.bank.dto.response.AccountDTO;

/**
 * @author laxmanthagan
 *
 */
public interface BankAccountService {
   List<AccountDTO> getBankAccountList();
   AccountDTO addOrUpdateAccount(RequestDTO requestDTO);
   AccountDTO depositInAccount(DepositRequestDTO depositRequestDTO);
   AccountDTO withdrawFromAccount(WithdrawRequestDTO withdrawRequestDTO);
}
