/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport;

import org.springframework.ws.NoEndpointFoundException;

/**
 * Sub-interface of {@link WebServiceConnection} that is aware of any server-side
 * situations where an endpoint is not found. Typically, this results in a special error
 * codes.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 * @see NoEndpointFoundException
 */
public interface EndpointAwareWebServiceConnection extends WebServiceConnection {

	/** Called when an endpoint is not found. */
	void endpointNotFound();

}
