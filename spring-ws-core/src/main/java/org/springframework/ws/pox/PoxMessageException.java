/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.pox;

import org.springframework.ws.WebServiceMessageException;

/**
 * Specific subclass of {@code WebServiceMessageException} for Plain Old XML messages.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public abstract class PoxMessageException extends WebServiceMessageException {

	public PoxMessageException(String msg) {
		super(msg);
	}

	public PoxMessageException(String msg, Throwable ex) {
		super(msg, ex);
	}

}
