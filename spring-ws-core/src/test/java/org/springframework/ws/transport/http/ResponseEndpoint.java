/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport.http;

import org.springframework.ws.context.MessageContext;
import org.springframework.ws.server.endpoint.MessageEndpoint;

/**
 * @author Arjen Poutsma
 */
public class ResponseEndpoint implements MessageEndpoint {

	@Override
	public void invoke(MessageContext messageContext) {
		messageContext.getResponse();
	}

}
