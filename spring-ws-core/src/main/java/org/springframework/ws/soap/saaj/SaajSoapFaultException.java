/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.saaj;

import org.springframework.ws.soap.SoapFaultException;

/**
 * A SAAJ {@link SoapFaultException}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SaajSoapFaultException extends SoapFaultException {

	public SaajSoapFaultException(String msg) {
		super(msg);
	}

	public SaajSoapFaultException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SaajSoapFaultException(Throwable ex) {
		super(ex);
	}

}
