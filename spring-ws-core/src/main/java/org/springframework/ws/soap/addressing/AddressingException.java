/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.addressing;

import org.springframework.ws.WebServiceException;

/**
 * Exception thrown in case on WS-Addressing errors.
 *
 * @author Arjen Poutsma
 * @since 1.5.0
 */
@SuppressWarnings("serial")
public class AddressingException extends WebServiceException {

	public AddressingException(String msg) {
		super(msg);
	}

	public AddressingException(String msg, Throwable ex) {
		super(msg, ex);
	}

}
