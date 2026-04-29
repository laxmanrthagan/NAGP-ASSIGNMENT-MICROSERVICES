package com.nagarro.nagp.stock.exchange.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nagarro.nagp.stock.exchange.dto.response.StockExchangeDTO;
import com.nagarro.nagp.stock.exchange.service.StockExchangeService;

/**
 * @author laxmanthagan
 *
 */
@Service
public class StockExchangeServiceImpl implements StockExchangeService {

	@Override
	public List<StockExchangeDTO> getCompaniesListedInStockExchange() {
		List<StockExchangeDTO> stockExchangeDTOList = new ArrayList<>();
		stockExchangeDTOList.add(new StockExchangeDTO("Apple", "APL", 90.0d, "+4.13", "+6.55%", 56565));
		stockExchangeDTOList.add(new StockExchangeDTO("Amazon", "AMZN", 180.0d, "+5.16", "+8.55%", 9605426));
		stockExchangeDTOList.add(new StockExchangeDTO("Microsoft", "MSFT", 170.0d, "+7.16", "+10.55%", 23434));
		stockExchangeDTOList.add(new StockExchangeDTO("Discovery", "DISC", 160.0d, "+5.36", "+5.55%", 444));
		stockExchangeDTOList.add(new StockExchangeDTO("Netflix", "NFLX", 120.0d, "+2.35", "+3.55%", 5464));
		stockExchangeDTOList.add(new StockExchangeDTO("Zoom", "ZM", 105.0d, "+3.23", "+5.55%", 3553));
		stockExchangeDTOList.add(new StockExchangeDTO("Paypal", "PYPL", 150.0d, "+5.37", "+.585%", 456456));
		stockExchangeDTOList.add(new StockExchangeDTO("Plug Power", "PLUG", 110.0d, "+2.32", "+6.55%", 3535));
		stockExchangeDTOList.add(new StockExchangeDTO("Atlassian", "TEAM", 130.0d, "+5.14", "+11.55%", 64646));
		return stockExchangeDTOList;
	}

}
