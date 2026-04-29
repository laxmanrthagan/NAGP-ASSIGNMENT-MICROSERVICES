package com.nagarro.nagp.notification.exception;

/**
 * @author laxmanthagan
 *
 */
public class NotificationException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NotificationException() {
		super();
	}
	
	public NotificationException(String errorMessage) {
		super(errorMessage);
	}

	public NotificationException(String errorMessage, Throwable err) {
		super(errorMessage, err);
	}

}
