package com.spring.cmbk.common.exception;

/**
 * The Class ProductServiceException.
 *
 * @author ChanakaKarunarathna
 */

public class ProductServiceException extends RuntimeException {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2650734110817628920L;


	/**
	 * Instantiates a new product service exception.
	 *
	 * @param message the message
	 */
	public ProductServiceException(String message) {
		super(message);
	}


	/**
	 * Instantiates a new product service exception.
	 *
	 * @param message the message
	 * @param cause the cause
	 */
	public ProductServiceException(String message, Throwable cause) {
		super(message, cause);
	}


	/**
	 * Instantiates a new product service exception.
	 *
	 * @param cause the cause
	 */
	public ProductServiceException(Throwable cause) {
		super(cause);
	}

}
