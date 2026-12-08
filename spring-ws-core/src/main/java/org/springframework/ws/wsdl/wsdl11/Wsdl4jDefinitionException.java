/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.wsdl.wsdl11;

import javax.wsdl.WSDLException;

import org.springframework.ws.wsdl.WsdlDefinitionException;

/**
 * Subclass of {@code WsdlDefinitionException} that wraps {@code WSDLException}s.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class Wsdl4jDefinitionException extends WsdlDefinitionException {

	public Wsdl4jDefinitionException(WSDLException ex) {
		super(ex.getMessage(), ex);
	}

}
