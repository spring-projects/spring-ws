/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.client.core;

import java.io.IOException;

import org.springframework.ws.WebServiceMessage;

/**
 * Defines the interface for objects than can resolve fault {@link WebServiceMessage}s.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
public interface FaultMessageResolver {

	/**
	 * Try to resolve the given fault message that got received.
	 * @param message the fault message
	 */
	void resolveFault(WebServiceMessage message) throws IOException;

}
