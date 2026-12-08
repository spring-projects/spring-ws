/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.client;

import java.net.URI;

import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.test.support.AssertionErrors;

/**
 * Matches {@link URI}s.
 *
 * @author Arjen Poutsma
 * @since 2.0
 */
class UriMatcher implements RequestMatcher {

	private final URI expected;

	UriMatcher(URI expected) {
		this.expected = expected;
	}

	@Override
	public void match(URI actual, WebServiceMessage request) {
		AssertionErrors.assertEquals("Unexpected connection", this.expected, actual, "Payload",
				request.getPayloadSource());
	}

}
