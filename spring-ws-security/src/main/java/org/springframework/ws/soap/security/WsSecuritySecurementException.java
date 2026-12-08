/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.security;

import org.jspecify.annotations.Nullable;

/**
 * Exception indicating that something went wrong during the securement of a message.
 * <p>
 * This is a checked exception since we want it to be caught, logged and handled rather
 * than cause the application to fail. Failure to secure a message is usually not a fatal
 * problem.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public abstract class WsSecuritySecurementException extends WsSecurityException {

	public WsSecuritySecurementException(String msg) {
		super(msg);
	}

	public WsSecuritySecurementException(@Nullable String msg, Throwable ex) {
		super(msg, ex);
	}

}
