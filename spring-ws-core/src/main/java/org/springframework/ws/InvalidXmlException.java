/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws;

import org.jspecify.annotations.Nullable;

/**
 * Exception thrown when a {@link WebServiceMessageFactory} cannot parse the XML passed on
 * to {@link WebServiceMessageFactory#createWebServiceMessage(java.io.InputStream)}.
 *
 * @author Arjen Poutsma
 * @since 2.0.4
 */
@SuppressWarnings("serial")
public final class InvalidXmlException extends WebServiceException {

	public InvalidXmlException(@Nullable String msg) {
		super(msg);
	}

	public InvalidXmlException(@Nullable String msg, Throwable ex) {
		super(msg, ex);
	}

}
