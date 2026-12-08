/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.stream;

import org.springframework.ws.WebServiceMessage;

/**
 * Sub-interface of {@link WebServiceMessage} that allows for setting a streaming payload.
 *
 * @author Arjen Poutsma
 * @since 2.0
 * @see StreamingPayload
 */
public interface StreamingWebServiceMessage extends WebServiceMessage {

	/**
	 * Sets the streaming payload for this message.
	 * @param payload the streaming payload
	 */
	void setStreamingPayload(StreamingPayload payload);

}
