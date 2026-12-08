/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.saaj;

import org.springframework.ws.soap.SoapHeaderException;

/**
 * A SAAJ {@link SoapHeaderException}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SaajSoapHeaderException extends SoapHeaderException {

	public SaajSoapHeaderException(String msg) {
		super(msg);
	}

	public SaajSoapHeaderException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SaajSoapHeaderException(Throwable ex) {
		super(ex);
	}

}
