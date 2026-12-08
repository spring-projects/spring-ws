/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport.http;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for {@link HttpComponents5MessageSender}.
 *
 * @author Lars Uffmann
 * @author Stephane Nicoll
 */
class HttpComponents5MessageSenderTests {

	@Test
	void afterPropertiesSetShouldProperlyInitializeHttpClient() throws Exception {
		HttpComponents5MessageSender messageSender = new HttpComponents5MessageSender();
		assertThat(messageSender).hasFieldOrPropertyWithValue("httpClient", null);
		messageSender.setConnectionTimeout(Duration.ofSeconds(1));

		messageSender.afterPropertiesSet();
		assertThat(messageSender.getHttpClient()).isNotNull();
	}

}
