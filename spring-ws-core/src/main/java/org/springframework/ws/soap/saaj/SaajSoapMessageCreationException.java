/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.saaj;

import org.springframework.ws.soap.SoapMessageCreationException;

/**
 * A SAAJ {@link SoapMessageCreationException}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SaajSoapMessageCreationException extends SoapMessageCreationException {

	public SaajSoapMessageCreationException(String msg) {
		super(msg);
	}

	public SaajSoapMessageCreationException(String msg, Throwable ex) {
		super(msg, ex);
	}

}
