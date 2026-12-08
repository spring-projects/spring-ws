/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap;

/**
 * Exception thrown when a SOAP header could not be accessed.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SoapHeaderException extends SoapMessageException {

	public SoapHeaderException(String msg) {
		super(msg);
	}

	public SoapHeaderException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SoapHeaderException(Throwable ex) {
		super("Could not access header: " + ex.getMessage(), ex);
	}

}
