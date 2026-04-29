package com.nagarro.nagp.bank.exception;

/**
 * @author laxmanthagan
 *
 */
public class BankAccountException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public BankAccountException() {
		super();
	}
	
	public BankAccountException(String errorMessage) {
		super(errorMessage);
	}

	public BankAccountException(String errorMessage, Throwable err) {
		super(errorMessage, err);
	}

}
