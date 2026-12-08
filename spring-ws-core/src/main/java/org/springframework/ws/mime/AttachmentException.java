/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.mime;

import org.springframework.ws.WebServiceMessageException;

/**
 * Exception thrown when a MIME attachment could not be accessed.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 * @see Attachment
 */
@SuppressWarnings("serial")
public class AttachmentException extends WebServiceMessageException {

	public AttachmentException(String msg) {
		super(msg);
	}

	public AttachmentException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public AttachmentException(Throwable ex) {
		super("Could not access body: " + ex.getMessage(), ex);
	}

}
