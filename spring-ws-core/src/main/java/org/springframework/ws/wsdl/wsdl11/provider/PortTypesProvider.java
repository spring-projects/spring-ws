/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.wsdl.wsdl11.provider;

import javax.wsdl.Definition;
import javax.wsdl.WSDLException;

/**
 * Strategy for adding {@link javax.wsdl.PortType}s to a {@link javax.wsdl.Definition}.
 * <p>
 * Used by {@link org.springframework.ws.wsdl.wsdl11.ProviderBasedWsdl4jDefinition}.
 *
 * @author Arjen Poutsma
 * @since 1.5.0
 */
public interface PortTypesProvider {

	void addPortTypes(Definition definition) throws WSDLException;

}
