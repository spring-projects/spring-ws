/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.server.endpoint.adapter.method;

import org.springframework.core.MethodParameter;
import org.springframework.ws.context.MessageContext;

/**
 * Implementation of {@link MethodArgumentResolver} that supports {@link MessageContext}
 * arguments.
 *
 * @author Arjen Poutsma
 * @since 2.0
 */
public class MessageContextMethodArgumentResolver implements MethodArgumentResolver {

	@Override
	public boolean supportsParameter(MethodParameter parameter) {
		return MessageContext.class.equals(parameter.getParameterType());
	}

	@Override
	public MessageContext resolveArgument(MessageContext messageContext, MethodParameter parameter) throws Exception {
		return messageContext;
	}

}
