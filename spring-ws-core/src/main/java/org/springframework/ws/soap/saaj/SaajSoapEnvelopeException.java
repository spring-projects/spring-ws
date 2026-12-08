/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.saaj;

import org.springframework.ws.soap.SoapEnvelopeException;

/**
 * A SAAJ {@link SoapEnvelopeException}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SaajSoapEnvelopeException extends SoapEnvelopeException {

	public SaajSoapEnvelopeException(String msg) {
		super(msg);
	}

	public SaajSoapEnvelopeException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SaajSoapEnvelopeException(Throwable ex) {
		super(ex);
	}

}
