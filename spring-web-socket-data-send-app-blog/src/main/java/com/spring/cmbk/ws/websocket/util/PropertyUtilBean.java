package com.spring.cmbk.ws.websocket.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author ChanakaKarunarathna
 */
@Component
public class PropertyUtilBean {

	@Value("${websocket.ping.interval}")
	private long wsPingInterval;

	@Value("${websocket.session.idle.timeout}")
	private String wsSessionIdleTimeout;

	@Value("${websocket.ping.enabled}")
	private boolean isWsPingEnabled;

	@Value("${websocket.binary.endpoint.name}")
	private String binaryEndpointName;

	@Value("${websocket.allowed.origins}")
	private String allowedOrigins;

	@Value("${websocket.text.max.buffer.size}")
	private int textMaxBufferSize;

	@Value("${websocket.binary.max.buffer.size}")
	private int binaryMaxBufferSize;

	@Value("${websocket.session.idle.timeout}")
	private int sessionIdleTimeout;

	public long getWsPingInterval() {
		return wsPingInterval;
	}

	public String getWsSessionIdleTimeout() {
		return wsSessionIdleTimeout;
	}

	public boolean isWsPingEnabled() {
		return isWsPingEnabled;
	}

	public String getBinaryEndpointName() {
		return binaryEndpointName;
	}

	public String getAllowedOrigins() {
		return allowedOrigins;
	}

	public int getTextMaxBufferSize() {
		return textMaxBufferSize;
	}

	public int getBinaryMaxBufferSize() {
		return binaryMaxBufferSize;
	}

	public int getSessionIdleTimeout() {
		return sessionIdleTimeout;
	}

}
