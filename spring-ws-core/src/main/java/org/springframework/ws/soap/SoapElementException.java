/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap;

/**
 * Exception thrown when a SOAP element could not be accessed.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SoapElementException extends SoapMessageException {

	public SoapElementException(String msg) {
		super(msg);
	}

	public SoapElementException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SoapElementException(Throwable ex) {
		super("Could not access element: " + ex.getMessage(), ex);
	}

}
