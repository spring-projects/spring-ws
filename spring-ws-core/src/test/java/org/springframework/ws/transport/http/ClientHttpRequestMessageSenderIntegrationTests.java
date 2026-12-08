/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport.http;

class ClientHttpRequestMessageSenderIntegrationTests
		extends AbstractHttpWebServiceMessageSenderIntegrationTests<ClientHttpRequestMessageSender> {

	@Override
	protected ClientHttpRequestMessageSender createMessageSender() {
		return new ClientHttpRequestMessageSender();
	}

}
