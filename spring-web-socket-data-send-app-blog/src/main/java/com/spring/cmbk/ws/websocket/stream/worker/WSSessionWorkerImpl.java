package com.spring.cmbk.ws.websocket.stream.worker;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.util.StopWatch;
import org.springframework.web.socket.BinaryMessage;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.PingMessage;
import org.springframework.web.socket.PongMessage;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.cmbk.ws.websocket.api.ClientResponseStatus;
import com.spring.cmbk.ws.websocket.api.common.ClientResponseEvent;
import com.spring.cmbk.ws.websocket.util.PropertyUtilBean;
import com.spring.cmbk.ws.websocket.util.spring.SpringContext;

/**
 * The Class WSSessionWorkerImpl.
 * 
 * @author chanaka.k
 * 
 */
public class WSSessionWorkerImpl implements WSSessionWorker {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LogManager.getLogger(WSSessionWorkerImpl.class);

	/** The json mapper. */
	private final ObjectMapper jsonMapper;

	/** The session elapsed timer. */
	private StopWatch sessionElapsedTimer = null;

	/** The session. */
	private WebSocketSession session;

	/** The executor service. */
	private final ExecutorService executorService;

	/** The thread pool task scheduler. */
	private final TaskScheduler threadPoolTaskScheduler;

	/** The last message received date. */
	private Date lastMessageReceivedDate = null;

	/** The ping future. */
	private ScheduledFuture<?> pingFuture;

	/** The web socket session idle timeout. */
	private Long webSocketSessionIdleTimeout = 0L;

	/** The pong message body. */
	private final byte[] pongMessageBody = "VUI_WEB_SOCKET_PONG".getBytes(StandardCharsets.UTF_8);
	
	/** The property util bean. */
    private final PropertyUtilBean propertyUtilBean;

	public WSSessionWorkerImpl(WebSocketSession session, ExecutorService executorService,
			TaskScheduler threadPoolTaskScheduler) {
		
		propertyUtilBean = SpringContext.getBean(PropertyUtilBean.class);

		jsonMapper = new ObjectMapper();
		this.session = session;
		this.executorService = executorService;
		this.threadPoolTaskScheduler = threadPoolTaskScheduler;
	}

	@Override
	public void onConnect() throws IOException {

		this.startSessionElapsedTimer();
		this.lastMessageReceivedDate = new Date();
		this.pingFuture = this.threadPoolTaskScheduler.scheduleWithFixedDelay(new WebSocketPingTask(),
				new Date(System.currentTimeMillis() + propertyUtilBean.getWsPingInterval()), // start
				propertyUtilBean.getWsPingInterval()); // delay
		this.webSocketSessionIdleTimeout = Long.parseLong(propertyUtilBean.getWsSessionIdleTimeout()) ;

	}

	@Override
	public void onDisconnect(CloseStatus status) throws IOException {
		try {
			this.stopSessionElapsedTimer();

			if (session != null && session.isOpen()) {
				session.close();
			}

			// cancel ping task
			if (this.pingFuture != null && !this.pingFuture.isCancelled()) {
				this.pingFuture.cancel(true);
			}
		} catch (Exception e) {
			logErrorMessage("GSA websocket close session error", e);
		}

		LOGGER.info(
				String.format("Closing the connection. Status [%d] Reason [%s]", status.getCode(), status.getReason()));

		session = null;

	}

	@Override
	public void onError(Throwable throwable) {

		LOGGER.error("GSA websocket transport error", throwable);
		notifyInternalServerError(new Exception("Websocket transport error", throwable));

	}

	// This is not supported at the moment
	@Override
	public void onBinaryMessage(BinaryMessage message) {
		closeWebSocket("BINARY_MESSAGES_NOT_SUPPORTED");
	}

	@Override
	public void onTextMessage(TextMessage message) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onPongMessage(PongMessage message) {
		// TODO Auto-generated method stub

	}

	/**
	 * Start session elapsed timer.
	 */
	private void startSessionElapsedTimer() {
		sessionElapsedTimer = new StopWatch();
		sessionElapsedTimer.start();

	}

	/**
	 * The Class WebSocketPingTask.
	 */
	class WebSocketPingTask implements Runnable {

		/**
		 * Run.
		 */
		@Override
		public void run() {
			// check last web socket request type and end session if timeout reached
			if ((new Date().getTime() - lastMessageReceivedDate.getTime()) >= webSocketSessionIdleTimeout) {

				// High level logging
				LOGGER.info("Closing web socket due to session idle timeout of " + webSocketSessionIdleTimeout + " ms");
				closeWebSocket();
			} else if ((new Date().getTime() - lastMessageReceivedDate.getTime()) >= propertyUtilBean.getWsPingInterval()
					&& propertyUtilBean.isWsPingEnabled()) {

				synchronized (session) {
					if (session != null && session.isOpen()) {
						try {
							session.sendMessage(new PingMessage(ByteBuffer.wrap(pongMessageBody)));
						} catch (IOException e) {
							logErrorMessage("Error while sending ping", e);
						}
					}
				}
			}
		}
	}

	/**
	 * Close web socket.
	 */
	private void closeWebSocket() {
		closeWebSocket(null);
	}

	/**
	 * Close web socket.
	 *
	 * @param msg the message
	 */
	private void closeWebSocket(final String msg) {
		synchronized (session) {
			if (session != null && session.isOpen()) {
				try {
					this.notifySessionTermination(msg);
					session.close();
				} catch (IOException e) {
					logErrorMessage("Error while closing websocket", e);
				}
			}
		}
	}

	/**
	 * Notify session termination.
	 *
	 * @param details the details
	 */
	private void notifySessionTermination(final String details) {
		ClientResponseStatus clientResponseStatus = new ClientResponseStatus();
		clientResponseStatus.setStatus(ClientResponseEvent.TERMINATE_SESSION.name());
		clientResponseStatus.setDescription(details);
	}

	/**
	 * Notify internal server error.
	 *
	 * @param e the exception
	 */
	private void notifyInternalServerError(Exception e) {
		ClientResponseStatus clientResponseStatus = new ClientResponseStatus();
		clientResponseStatus.setStatus(ClientResponseEvent.INTERNAL_SERVER_ERROR.name());
		clientResponseStatus.setDescription(e.getMessage());
	}

	/**
	 * Log error message.
	 *
	 * @param message   the message
	 * @param throwable the throwable
	 */
	private void logErrorMessage(String message, Throwable throwable) {
		LOGGER.info("Error >>  message :" + message + " Throwable message :" + throwable);
	}

	/**
	 * Stop session elapsed timer.
	 */
	private void stopSessionElapsedTimer() {
		if (sessionElapsedTimer != null) {
			sessionElapsedTimer.stop();
			sessionElapsedTimer = null;
		}
	}
}
