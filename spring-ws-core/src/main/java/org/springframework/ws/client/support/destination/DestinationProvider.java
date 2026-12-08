/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.client.support.destination;

import java.net.URI;

import org.jspecify.annotations.Nullable;

/**
 * Strategy interface for providing a
 * {@link org.springframework.ws.client.core.WebServiceTemplate} destination URI at
 * runtime.
 * <p>
 * Typically implemented by providers that use WSDL, a UDDI registry, or some other form
 * to determine the destination URI.
 *
 * @author Arjen Poutsma
 * @since 1.5.4
 * @see org.springframework.ws.client.core.WebServiceTemplate#setDestinationProvider(DestinationProvider)
 */
public interface DestinationProvider {

	/**
	 * Return the destination URI.
	 * @return the destination URI
	 */
	@Nullable URI getDestination();

}
