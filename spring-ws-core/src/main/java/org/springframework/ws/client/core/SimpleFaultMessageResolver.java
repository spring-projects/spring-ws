/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.client.core;

import org.springframework.ws.FaultAwareWebServiceMessage;
import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.client.WebServiceFaultException;

/**
 * Simple fault resolver that simply throws a {@link WebServiceFaultException} when a
 * fault occurs.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 * @see WebServiceFaultException
 */
public class SimpleFaultMessageResolver implements FaultMessageResolver {

	/** Throws a new {@code WebServiceFaultException}. */
	@Override
	public void resolveFault(WebServiceMessage message) {
		if (message instanceof FaultAwareWebServiceMessage) {
			throw new WebServiceFaultException((FaultAwareWebServiceMessage) message);
		}
		else {
			throw new WebServiceFaultException("Message has unknown fault: " + message);
		}
	}

}
