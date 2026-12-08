/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws;

/**
 * Base class for all web service message exceptions.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public abstract class WebServiceMessageException extends WebServiceException {

	/** Constructor for {@code WebServiceMessageException}. */
	public WebServiceMessageException(String msg) {
		super(msg);
	}

	/** Constructor for {@code WebServiceMessageException}. */
	public WebServiceMessageException(String msg, Throwable ex) {
		super(msg, ex);
	}

}
