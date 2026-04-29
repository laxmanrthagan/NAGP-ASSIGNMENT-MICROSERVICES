package com.nagarro.nagp.stock.exchange.controller;

import java.util.List;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.nagarro.nagp.stock.exchange.dto.request.StockExchangeBuySellRequestDTO;
import com.nagarro.nagp.stock.exchange.dto.response.StockExchangeBuySellResponseDTO;
import com.nagarro.nagp.stock.exchange.dto.response.StockExchangeDTO;
import com.nagarro.nagp.stock.exchange.service.StockExchangeService;

/**
 * @author laxmanthagan
 *
 */
@RestController
@RequestMapping("stock-exchange")
public class StockExchangeController {
	private static final Logger log = LoggerFactory.getLogger(StockExchangeController.class);
	@Autowired
	StockExchangeService stockExchangeService;

	@GetMapping("/stocks/non-secure")
	List<StockExchangeDTO> getBankAccountListNonSecure() {
		return stockExchangeService.getCompaniesListedInStockExchange();
	}

	@GetMapping("/stocks")
	List<StockExchangeDTO> getBankAccountListSecure() {
		return stockExchangeService.getCompaniesListedInStockExchange();
	}

	@PostMapping(path = "/stock/buy", consumes = "application/json", produces = "application/json")
	@ResponseBody
	StockExchangeBuySellResponseDTO stockBuy(@RequestBody StockExchangeBuySellRequestDTO stockExchangeBuyRequestDTO) {
		log.info("======>>>>" + stockExchangeBuyRequestDTO.getStockName()
				+ " Stock bought sucessfully in stock exchange" + "<<<=======");
		StockExchangeBuySellResponseDTO response =stockResponse("Stock Buy",stockExchangeBuyRequestDTO);
		log.info("Stock::"+response.getStockName() + " BOUGHT" +" Price Per Share::"+response.getPricePershare());
		return response;
	}

	@PostMapping(path = "/stock/sell", consumes = "application/json", produces = "application/json")
	StockExchangeBuySellResponseDTO stockSell(@RequestBody StockExchangeBuySellRequestDTO stockExchangeBuyRequestDTO) {
		log.info("======>>>>" + stockExchangeBuyRequestDTO.getStockName() + " Stock sold sucessfully in stock exchange"
				+ "<<<=======");
		StockExchangeBuySellResponseDTO response = stockResponse("Stock Sell",stockExchangeBuyRequestDTO);
		log.info("Stock::"+response.getStockName() + " SOLD" +" Price Per Share::"+response.getPricePershare());
		return stockResponse("Stock Sell",stockExchangeBuyRequestDTO);
	}

	private StockExchangeBuySellResponseDTO stockResponse(String requestType, StockExchangeBuySellRequestDTO stockExchangeBuyRequestDTO) {
		StockExchangeBuySellResponseDTO stockExchangeBuySellResponseDTO = new StockExchangeBuySellResponseDTO();
		stockExchangeBuySellResponseDTO.setNumberOfShares(stockExchangeBuyRequestDTO.getNumberOfShares());
		stockExchangeBuySellResponseDTO.setPricePershare(Double.valueOf(new Random().nextInt(10)));
		stockExchangeBuySellResponseDTO.setStockName(stockExchangeBuyRequestDTO.getStockName());
		stockExchangeBuySellResponseDTO.setStockSymbol(stockExchangeBuyRequestDTO.getStockSymbol());
		stockExchangeBuySellResponseDTO.setRemarks(requestType+" Request served successfully");
		return stockExchangeBuySellResponseDTO;
	}

}
