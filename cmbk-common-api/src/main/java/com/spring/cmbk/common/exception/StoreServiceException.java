package com.spring.cmbk.common.exception;

/**
 * The Class StoreServiceException.
 *
 * @author ChanakaKarunarathna
 */

public class StoreServiceException extends RuntimeException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -545861245999077457L;


	/**
	 * Instantiates a new store service exception.
	 *
	 * @param message the message
	 */
	public StoreServiceException(String message) {
		super(message); 
	}

	/**
	 * Instantiates a new store service exception.
	 *
	 * @param message the message
	 * @param cause the cause
	 */
	public StoreServiceException(String message, Throwable cause) {
		super(message, cause);
	}


	/**
	 * Instantiates a new store service exception.
	 *
	 * @param cause the cause
	 */
	public StoreServiceException(Throwable cause) {
		super(cause);
	}

}
