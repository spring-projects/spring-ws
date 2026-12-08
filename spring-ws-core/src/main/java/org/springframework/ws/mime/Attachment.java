/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.mime;

import java.io.IOException;
import java.io.InputStream;

import jakarta.activation.DataHandler;

/**
 * Represents an attachment to a {@link org.springframework.ws.mime.MimeMessage}.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 * @see MimeMessage#getAttachments()
 * @see MimeMessage#addAttachment
 */
public interface Attachment {

	/**
	 * Returns the content identifier of the attachment.
	 * @return the content id, or {@code null} if empty or not defined
	 */
	String getContentId();

	/**
	 * Returns the content type of the attachment.
	 * @return the content type, or {@code null} if empty or not defined
	 */
	String getContentType();

	/**
	 * Return an {@code InputStream} to read the contents of the attachment from. The user
	 * is responsible for closing the stream.
	 * @return the contents of the file as stream, or an empty stream if empty
	 * @throws IOException in case of access I/O errors
	 */
	InputStream getInputStream() throws IOException;

	/**
	 * Returns the size of the attachment in bytes. Returns {@code -1} if the size cannot
	 * be determined.
	 * @return the size of the attachment, {@code 0} if empty, or {@code -1} if the size
	 * cannot be determined
	 */
	long getSize();

	/**
	 * Returns the data handler of the attachment.
	 * @return the data handler of the attachment
	 */
	DataHandler getDataHandler();

}
