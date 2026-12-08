/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.saaj;

import org.springframework.ws.mime.AttachmentException;

/**
 * Exception thrown when a {@link SaajAttachment} could not be accessed.
 *
 * @author Arjen Poutsma
 */
@SuppressWarnings("serial")
public class SaajAttachmentException extends AttachmentException {

	public SaajAttachmentException(String msg) {
		super(msg);
	}

	public SaajAttachmentException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public SaajAttachmentException(Throwable ex) {
		super(ex);
	}

}
