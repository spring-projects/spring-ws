/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.axiom;

import org.springframework.ws.soap.SoapEnvelopeException;

/**
 * Axiom-specific {@link SoapEnvelopeException}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class AxiomSoapEnvelopeException extends SoapEnvelopeException {

	public AxiomSoapEnvelopeException(String msg) {
		super(msg);
	}

	public AxiomSoapEnvelopeException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public AxiomSoapEnvelopeException(Throwable ex) {
		super(ex);
	}

}
