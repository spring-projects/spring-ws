/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.server.endpoint;

import org.jspecify.annotations.Nullable;

import org.springframework.ws.context.MessageContext;
import org.springframework.ws.server.EndpointExceptionResolver;

/**
 * A composite of {@linkplain AbstractEndpointExceptionResolver endpoint exception
 * resolvers}.
 *
 * @author Stephane Nicoll
 * @since 4.1.0
 */
public class CompositeEndpointExceptionResolver implements EndpointExceptionResolver {

	private final Iterable<AbstractEndpointExceptionResolver> resolvers;

	public CompositeEndpointExceptionResolver(Iterable<AbstractEndpointExceptionResolver> resolvers) {
		this.resolvers = resolvers;
	}

	@Override
	public final boolean resolveException(MessageContext messageContext, @Nullable Object endpoint, Exception ex) {
		AbstractEndpointExceptionResolver currentResolver = null;
		for (AbstractEndpointExceptionResolver resolver : this.resolvers) {
			currentResolver = resolver;
			if (currentResolver.resolveException(messageContext, endpoint, ex)) {
				return true;
			}
		}
		if (currentResolver != null) {
			currentResolver.logException(messageContext, ex);
		}
		return false;
	}

}
