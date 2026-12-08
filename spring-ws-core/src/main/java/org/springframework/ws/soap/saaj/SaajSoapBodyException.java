/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.saaj;

import org.springframework.ws.soap.SoapBodyException;

/**
 * A SAAJ {@link SoapBodyException}.
 *
 * @author Arjen Poutsma
 */
@SuppressWarnings("serial")
public class SaajSoapBodyException extends SoapBodyException {

	public SaajSoapBodyException(String msg) {
		super(msg);
	}

	public SaajSoapBodyException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SaajSoapBodyException(Throwable ex) {
		super(ex);
	}

}
