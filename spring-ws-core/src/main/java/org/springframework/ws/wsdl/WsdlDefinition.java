/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.wsdl;

import javax.xml.transform.Source;

/**
 * Represents an abstraction for WSDL definitions.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
public interface WsdlDefinition {

	/**
	 * Returns the {@code Source} of the definition.
	 * @return the {@code Source} of this WSDL definition
	 */
	Source getSource();

}
