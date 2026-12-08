/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap;

/**
 * Exception thrown when a SOAP fault could not be accessed.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SoapFaultException extends SoapEnvelopeException {

	public SoapFaultException(String msg) {
		super(msg);
	}

	public SoapFaultException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SoapFaultException(Throwable ex) {
		super("Could not access fault: " + ex.getMessage(), ex);
	}

}
