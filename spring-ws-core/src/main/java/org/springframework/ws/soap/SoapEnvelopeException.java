/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap;

/**
 * Exception thrown when a SOAP body could not be accessed.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SoapEnvelopeException extends SoapMessageException {

	public SoapEnvelopeException(String msg) {
		super(msg);
	}

	public SoapEnvelopeException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SoapEnvelopeException(Throwable ex) {
		super("Could not access envelope: " + ex.getMessage(), ex);
	}

}
