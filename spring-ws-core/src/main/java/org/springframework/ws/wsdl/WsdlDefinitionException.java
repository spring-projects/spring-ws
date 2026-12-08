/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.wsdl;

import org.jspecify.annotations.Nullable;

import org.springframework.ws.WebServiceException;

/**
 * Base class for all WSDL definition exceptions.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class WsdlDefinitionException extends WebServiceException {

	public WsdlDefinitionException(String reason) {
		super(reason);
	}

	public WsdlDefinitionException(@Nullable String reason, Throwable throwable) {
		super(reason, throwable);
	}

}
