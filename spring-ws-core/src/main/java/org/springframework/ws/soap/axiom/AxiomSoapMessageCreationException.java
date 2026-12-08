/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.axiom;

import org.springframework.ws.soap.SoapMessageCreationException;

/**
 * Axiom-specific {@link SoapMessageCreationException}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class AxiomSoapMessageCreationException extends SoapMessageCreationException {

	public AxiomSoapMessageCreationException(String msg) {
		super(msg);
	}

	public AxiomSoapMessageCreationException(String msg, Throwable ex) {
		super(msg, ex);
	}

}
