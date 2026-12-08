/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.client;

import org.jspecify.annotations.Nullable;

import org.springframework.ws.FaultAwareWebServiceMessage;

/**
 * Thrown by {@code SimpleFaultMessageResolver} when the response message has a fault.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class WebServiceFaultException extends WebServiceClientException {

	private final @Nullable FaultAwareWebServiceMessage faultMessage;

	/** Create a new instance of the {@code WebServiceFaultException} class. */
	public WebServiceFaultException(String msg) {
		super(msg);
		this.faultMessage = null;
	}

	/**
	 * Create a new instance of the {@code WebServiceFaultException} class.
	 * @param faultMessage the fault message
	 */
	public WebServiceFaultException(FaultAwareWebServiceMessage faultMessage) {
		super(faultMessage.getFaultReason());
		this.faultMessage = faultMessage;
	}

	/** Returns the fault message. */
	public @Nullable FaultAwareWebServiceMessage getWebServiceMessage() {
		return this.faultMessage;
	}

}
