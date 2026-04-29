package com.nagarro.nagp.trading.exception;

/**
 * @author laxmanthagan
 *
 */
public class TradingAccountException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public TradingAccountException() {
		super();
	}

	public TradingAccountException(String errorMessage) {
		super(errorMessage);
	}

	public TradingAccountException(String errorMessage, Throwable err) {
		super(errorMessage, err);
	}

}
