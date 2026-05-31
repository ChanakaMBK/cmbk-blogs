package com.spring.cmbk.ws.websocket.stream.worker;

import java.io.IOException;

import org.springframework.web.socket.BinaryMessage;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.PongMessage;
import org.springframework.web.socket.TextMessage;

/**
 * The Interface WSSessionWorker.
 * 
 * @author chanaka.k
 */
public interface WSSessionWorker {

	/**
	 * Called when an WebSocket session is created and connected. Can be used to
	 * initialize resources required to be used during the WebSocket session.
	 *
	 * @throws IOException the exception throws when an error occurred during
	 *                     initializing the connectivity
	 */
	void onConnect() throws IOException;

	/**
	 * Called when the WebSocket session gets closed. Can be used to cleanup
	 * resources used during this WebSocket session.
	 *
	 * @param status the disconnect status
	 * @throws IOException the exception throws when an error occurred during
	 *                     cleaning up the resources
	 */
	void onDisconnect(CloseStatus status) throws IOException;

	/**
	 * Called when an WebSocket transport error occurred.
	 *
	 * @param throwable the webSocket transport error occurred
	 */
	void onError(Throwable throwable);

	/**
	 * Called when the WebSocket client posts a binary message.
	 *
	 * @param message the binary payload
	 */
	void onBinaryMessage(BinaryMessage message);

	/**
	 * Called when the WebSocket client posts a text message.
	 *
	 * @param message the text payload
	 */
	void onTextMessage(TextMessage message);

	/**
	 * Called when the WebSocket client posts a pong message.
	 *
	 * @param message the pong payload
	 */
	void onPongMessage(PongMessage message);

}
