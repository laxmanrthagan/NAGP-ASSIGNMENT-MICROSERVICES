package com.nagarro.nagp.ach.exception;
/**
 * @author laxmanthagan
 *
 */
public class ACHTransferException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ACHTransferException() {
		super();
	}
	
	public ACHTransferException(String errorMessage) {
		super(errorMessage);
	}

	public ACHTransferException(String errorMessage, Throwable err) {
		super(errorMessage, err);
	}

}
