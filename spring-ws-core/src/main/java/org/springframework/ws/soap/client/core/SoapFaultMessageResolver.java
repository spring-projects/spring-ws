/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.client.core;

import java.io.IOException;

import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.client.core.FaultMessageResolver;
import org.springframework.ws.soap.SoapMessage;
import org.springframework.ws.soap.client.SoapFaultClientException;

/**
 * Simple fault resolver that simply throws a {@link SoapFaultClientException} when a
 * fault occurs.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 * @see SoapFaultClientException
 */
public class SoapFaultMessageResolver implements FaultMessageResolver {

	@Override
	public void resolveFault(WebServiceMessage message) throws IOException {
		SoapMessage soapMessage = (SoapMessage) message;
		throw new SoapFaultClientException(soapMessage);
	}

}
