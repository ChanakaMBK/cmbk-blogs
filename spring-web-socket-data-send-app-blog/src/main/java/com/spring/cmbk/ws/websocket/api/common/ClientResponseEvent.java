package com.spring.cmbk.ws.websocket.api.common;

import com.fasterxml.jackson.annotation.JsonFormat;

@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum ClientResponseEvent {

	/** The text processed. */
	TEXT_PROCESSED(1100, "Text processed."),

	/** The terminate session. */
	TERMINATE_SESSION(1201, "Terminate current session."),

	/** The internal server error. */
	INTERNAL_SERVER_ERROR(2300, "Internal server error occurred.");

	/** The code. */
	private final int code;

	/** The description. */
	private final String description;

	/**
	 * Instantiates a new client response event.
	 *
	 * @param code        the code
	 * @param description the description
	 */
	ClientResponseEvent(int code, String description) {
		this.code = code;
		this.description = description;
	}

	/**
	 * Utility method to expose current enum value as String.
	 *
	 * @return the current enum value as String
	 */
	public String getName() {
		return name();
	}

	/**
	 * Gets the response event code.
	 *
	 * @return the response event code
	 */
	public int getCode() {
		return code;
	}

	/**
	 * Gets the response event description.
	 *
	 * @return the response event description
	 */
	public String getDescription() {
		return description;
	}

}
