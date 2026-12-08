/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.pox.dom;

import org.springframework.ws.pox.PoxMessageException;

/**
 * Specific subclass of {@code PoxMessageException} for DOM Plain Old XML messages.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class DomPoxMessageException extends PoxMessageException {

	public DomPoxMessageException(String msg) {
		super(msg);
	}

	public DomPoxMessageException(String msg, Throwable ex) {
		super(msg, ex);
	}

}
