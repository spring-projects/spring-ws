/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.client.support.destination;

import org.springframework.ws.client.WebServiceClientException;

/**
 * Thrown by a {@link DestinationProvider} when it cannot provide a destination.
 *
 * @author Arjen Poutsma
 * @since 1.5.4
 */
@SuppressWarnings("serial")
public class DestinationProvisionException extends WebServiceClientException {

	public DestinationProvisionException(String msg) {
		super(msg);
	}

	public DestinationProvisionException(String msg, Throwable ex) {
		super(msg, ex);
	}

}
