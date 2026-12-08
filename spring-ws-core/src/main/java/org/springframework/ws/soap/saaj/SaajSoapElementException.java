/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.saaj;

import org.springframework.ws.soap.SoapElementException;

/**
 * A SAAJ {@link SoapElementException}.
 *
 * @author Arjen Poutsma
 */
@SuppressWarnings("serial")
public class SaajSoapElementException extends SoapElementException {

	public SaajSoapElementException(String msg) {
		super(msg);
	}

	public SaajSoapElementException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SaajSoapElementException(Throwable ex) {
		super(ex);
	}

}
