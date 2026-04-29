package com.nagarro.nagp.stock.exchange.service;

import java.util.List;

import com.nagarro.nagp.stock.exchange.dto.response.StockExchangeDTO;

/**
 * @author laxmanthagan
 *
 */
public interface StockExchangeService {
  List<StockExchangeDTO> getCompaniesListedInStockExchange();
}
