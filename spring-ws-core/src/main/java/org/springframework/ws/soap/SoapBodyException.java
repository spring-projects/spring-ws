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
public class SoapBodyException extends SoapMessageException {

	public SoapBodyException(String msg) {
		super(msg);
	}

	public SoapBodyException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SoapBodyException(Throwable ex) {
		super("Could not access body: " + ex.getMessage(), ex);
	}

}
