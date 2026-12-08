/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.client;

import java.io.IOException;
import java.net.URI;

import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.WebServiceMessageFactory;

/**
 * Implementation of {@link ResponseCreator} that holds an error message.
 *
 * @author Arjen Poutsma
 * @author Lukas Krecan
 * @since 2.0
 */
class ErrorResponseCreator implements ResponseCreator {

	private final String errorMessage;

	ErrorResponseCreator(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	@Override
	public WebServiceMessage createResponse(URI uri, WebServiceMessage request, WebServiceMessageFactory factory)
			throws IOException {
		throw new UnsupportedOperationException();
	}

	String getErrorMessage() {
		return this.errorMessage;
	}

}
