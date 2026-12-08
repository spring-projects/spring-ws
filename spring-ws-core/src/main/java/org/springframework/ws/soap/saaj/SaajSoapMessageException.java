/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.saaj;

import org.springframework.ws.soap.SoapMessageException;

/**
 * A SAAJ {@link SoapMessageException}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class SaajSoapMessageException extends SoapMessageException {

	public SaajSoapMessageException(String msg) {
		super(msg);
	}

	public SaajSoapMessageException(String msg, Throwable ex) {
		super(msg, ex);
	}

}
