/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport.http;

class JdkHttpClientMessageSenderIntegrationTests
		extends AbstractHttpWebServiceMessageSenderIntegrationTests<JdkHttpClientMessageSender> {

	@Override
	protected JdkHttpClientMessageSender createMessageSender() {
		return new JdkHttpClientMessageSender();
	}

}
