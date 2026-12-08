/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.client;

import java.io.IOException;

import org.jspecify.annotations.Nullable;

/**
 * Exception thrown whenever an I/O error occurs on the client-side.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class WebServiceIOException extends WebServiceClientException {

	/**
	 * Create a new instance of the {@code WebServiceIOException} class.
	 * @param msg the detail message
	 */
	public WebServiceIOException(@Nullable String msg) {
		super(msg);
	}

	/**
	 * Create a new instance of the {@code WebServiceIOException} class.
	 * @param msg the detail message
	 * @param ex the root {@link IOException}
	 */
	public WebServiceIOException(String msg, IOException ex) {
		super(msg, ex);
	}

}
