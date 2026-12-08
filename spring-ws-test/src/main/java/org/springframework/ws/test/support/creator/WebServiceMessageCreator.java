/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.support.creator;

import java.io.IOException;

import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.WebServiceMessageFactory;

/**
 * Defines the general contract for creating messages used in test scenarios.
 *
 * @author Arjen Poutsma
 * @since 2.0
 */
public interface WebServiceMessageCreator {

	/**
	 * Create a message.
	 * @param messageFactory the message that can be used to create the message
	 * @throws IOException in case of I/O errors
	 */
	WebServiceMessage createMessage(WebServiceMessageFactory messageFactory) throws IOException;

}
