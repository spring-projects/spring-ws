/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport.http;

import org.apache.hc.client5.http.classic.ExecChainHandler;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class HttpComponents5ContentTypeIntegrationTests
		extends AbstractHttpWebServiceMessageSenderIntegrationTests<AbstractHttpComponents5MessageSender> {

	@Override
	protected AbstractHttpComponents5MessageSender createMessageSender() {
		ExecChainHandler testHandler = (request, scope, chain) -> {
			assertThat(request.getEntity().getContentType()).isNotBlank();
			return chain.proceed(request, scope);
		};
		HttpComponents5ClientFactory factory = HttpComponents5ClientFactory.withDefaults();
		factory.addClientBuilderCustomizer(
				builder -> builder.addExecInterceptorFirst("handler with assertion", testHandler));
		return new SimpleHttpComponents5MessageSender(factory.build());
	}

}
