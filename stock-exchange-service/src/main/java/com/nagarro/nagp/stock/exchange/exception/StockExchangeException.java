package com.nagarro.nagp.stock.exchange.exception;

/**
 * @author laxmanthagan
 *
 */
public class StockExchangeException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public StockExchangeException() {
		super();
	}
	
	public StockExchangeException(String errorMessage) {
		super(errorMessage);
	}

	public StockExchangeException(String errorMessage, Throwable err) {
		super(errorMessage, err);
	}

}
