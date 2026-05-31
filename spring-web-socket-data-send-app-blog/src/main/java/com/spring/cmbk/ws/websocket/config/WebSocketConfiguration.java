package com.spring.cmbk.ws.websocket.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import org.springframework.web.socket.server.standard.ServletServerContainerFactoryBean;

import com.spring.cmbk.ws.websocket.stream.StreamingWebSocketHandler;
import com.spring.cmbk.ws.websocket.util.PropertyUtilBean;

/**
 * The Class WebSocketConfiguration.
 * 
 * @author chanaka.k
 */

@Configuration
@EnableAsync
@EnableWebSocket
@EnableScheduling
public class WebSocketConfiguration {
	
	@Autowired
    private PropertyUtilBean propertyUtilBean; 

	@Lazy
	@Autowired
	private StreamingWebSocketHandler streamingWebSocketHandler;

	@Component
	public class CustomWebSocketConfigurer implements WebSocketConfigurer {

		/**
		 * Adding endpoints to web socket registry.
		 *
		 * @param registry the web socket handler registry
		 */
		@Override
		public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
			
			String binaryEndpointName = propertyUtilBean.getBinaryEndpointName();
		    String allowedOrigins = propertyUtilBean.getAllowedOrigins();
		    
			registry.addHandler(streamingWebSocketHandler, binaryEndpointName).setAllowedOrigins(allowedOrigins);
		}
	}

	@Bean
	public ServletServerContainerFactoryBean createWebSocketContainer() {
		
		int textMaxBufferSize = propertyUtilBean.getTextMaxBufferSize();
	    int binaryMaxBufferSize = propertyUtilBean.getBinaryMaxBufferSize();
	    int sessionIdleTimeout = propertyUtilBean.getSessionIdleTimeout();

		ServletServerContainerFactoryBean container = new ServletServerContainerFactoryBean();
		container.setMaxTextMessageBufferSize(textMaxBufferSize);
		container.setMaxBinaryMessageBufferSize(binaryMaxBufferSize);
		container.setMaxSessionIdleTimeout(new Long(sessionIdleTimeout));

		return container;
	}

	@Bean("wsPingThreadPoolTaskScheduler")
	public TaskScheduler taskScheduler() {
		return new ThreadPoolTaskScheduler();
	}

}
