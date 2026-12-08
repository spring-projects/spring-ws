/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.axiom;

import javax.xml.transform.Result;
import javax.xml.transform.Source;

import org.jspecify.annotations.Nullable;

/**
 * Defines the contract for payloads in Axiom.
 *
 * @author Arjen Poutsma
 * @since 1.5.2
 */
abstract class Payload {

	/**
	 * Returns the source of the payload.
	 * @return the source of the payload
	 */
	public abstract @Nullable Source getSource();

	/**
	 * Returns the result of the payload.
	 * @return the result of the payload
	 */
	public abstract Result getResult();

}
