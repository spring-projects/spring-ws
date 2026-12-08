/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.axiom;

import org.springframework.ws.soap.SoapHeaderException;

/**
 * Axiom-specific {@link SoapHeaderException}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class AxiomSoapHeaderException extends SoapHeaderException {

	public AxiomSoapHeaderException(String msg) {
		super(msg);
	}

	public AxiomSoapHeaderException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public AxiomSoapHeaderException(Throwable ex) {
		super(ex);
	}

}
