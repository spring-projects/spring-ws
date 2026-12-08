/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.axiom;

import org.springframework.ws.soap.SoapElementException;

/**
 * Axiom-specific {@link SoapElementException}.
 *
 * @author Arjen Poutsma
 */
@SuppressWarnings("serial")
public class AxiomSoapElementException extends SoapElementException {

	public AxiomSoapElementException(String msg) {
		super(msg);
	}

	public AxiomSoapElementException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public AxiomSoapElementException(Throwable ex) {
		super(ex);
	}

}
