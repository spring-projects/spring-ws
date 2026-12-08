/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.axiom;

import org.springframework.ws.soap.SoapEnvelopeException;

/**
 * Exception thrown when an Axiom SOAP body could not be accessed.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class AxiomSoapBodyException extends SoapEnvelopeException {

	public AxiomSoapBodyException(String msg) {
		super(msg);
	}

	public AxiomSoapBodyException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public AxiomSoapBodyException(Throwable ex) {
		super(ex);
	}

}
