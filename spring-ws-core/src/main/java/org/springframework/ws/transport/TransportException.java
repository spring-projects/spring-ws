/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport;

import java.io.IOException;

import org.jspecify.annotations.Nullable;

/**
 * Abstract base class for exceptions related to the transport layer.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public abstract class TransportException extends IOException {

	protected TransportException(@Nullable String msg) {
		super(msg);
	}

	protected TransportException(String msg, Throwable cause) {
		super(msg);
		initCause(cause);
	}

}
