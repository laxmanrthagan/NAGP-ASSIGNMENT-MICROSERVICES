package com.nagarro.nagp.trading.service;

import java.util.List;

import com.nagarro.nagp.trading.dto.request.DepositRequestDTO;
import com.nagarro.nagp.trading.dto.request.StockRequestDTO;
import com.nagarro.nagp.trading.dto.request.WithdrawRequestDTO;
import com.nagarro.nagp.trading.dto.response.AccountDTO;
import com.nagarro.nagp.trading.dto.response.StockDTO;

/**
 * @author laxmanthagan
 *
 */
public interface TradingAccountService {
   List<AccountDTO> getTradingAccountList();
   AccountDTO depositFundFromBank(DepositRequestDTO depositRequestDTO);
   AccountDTO withdrawFundFromAccount(WithdrawRequestDTO withdrawRequestDTO);
   StockDTO stockBuy(StockRequestDTO stockRequestDTO);
   StockDTO stockSell(StockRequestDTO stockRequestDTO);
   List<StockDTO> getTradingStockList();

}
