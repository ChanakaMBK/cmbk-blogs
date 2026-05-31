package com.spring.cmbk.ws.websocket.stream;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.annotation.PostConstruct;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.BinaryWebSocketHandler;

import com.spring.cmbk.ws.websocket.stream.worker.WSSessionWorker;

/**
 * The Class StreamingWebSocketHandler.
 * 
 * @author chanaka.k
 */

@Component
public class StreamingWebSocketHandler extends BinaryWebSocketHandler {

	/** The logger. */
	private final Logger log = LogManager.getLogger(StreamingWebSocketHandler.class);

	/** The workers. */
	private final ConcurrentHashMap<WebSocketSession, WSSessionWorker> workers = new ConcurrentHashMap<>();

	/** The executor service. */
	private ExecutorService executorService;

	@Value("${websocket.streaming.threads.pool.size}")
	private String maxPoolThreads;

	/** The ws ping thread pool task scheduler. */
	@Autowired
	@Qualifier("wsPingThreadPoolTaskScheduler")
	private TaskScheduler wsPingThreadPoolTaskScheduler;

	/**
	 * Init.
	 */
	@PostConstruct
	public void init() {
		executorService = Executors.newScheduledThreadPool(Integer.parseInt(maxPoolThreads));
	}

	/**
	 * Handle text message.
	 *
	 * @param session the web socket session
	 * @param message the text message
	 */
	@Override
	protected void handleTextMessage(WebSocketSession session, TextMessage message) {

		log.info("Handle Text Message >>> Session : " + session.getId() + " " + " message : " + message);

		WSSessionWorker sessionWorker = workers.get(session);
		if (sessionWorker != null) {
			sessionWorker.onTextMessage(message);
		}
	}

}
