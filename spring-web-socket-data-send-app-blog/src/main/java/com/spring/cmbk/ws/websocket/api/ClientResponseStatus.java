package com.spring.cmbk.ws.websocket.api;

/**
 * The Class ClientResponseStatus.
 * 
 * @author chanaka.k
 */
public class ClientResponseStatus {

	private String status;

	private String description;

	public ClientResponseStatus() {
	}

	public ClientResponseStatus(String status, String description) {
		super();
		this.status = status;
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
