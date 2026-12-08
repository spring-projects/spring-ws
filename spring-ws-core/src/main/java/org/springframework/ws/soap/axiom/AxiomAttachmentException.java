/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.axiom;

import org.springframework.ws.mime.AttachmentException;

/**
 * Exception thrown when a {@link AxiomAttachment} could not be accessed.
 *
 * @author Arjen Poutsma
 */
@SuppressWarnings("serial")
public class AxiomAttachmentException extends AttachmentException {

	public AxiomAttachmentException(String msg) {
		super(msg);
	}

	public AxiomAttachmentException(String msg, Throwable ex) {
		super(msg, ex);
	}

	public AxiomAttachmentException(Throwable ex) {
		super(ex);
	}

}
