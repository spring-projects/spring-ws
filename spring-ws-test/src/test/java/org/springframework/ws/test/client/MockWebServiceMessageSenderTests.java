/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.client;

import java.net.URI;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

class MockWebServiceMessageSenderTests {

	private MockWebServiceMessageSender sender;

	@BeforeEach
	void setUp() {
		this.sender = new MockWebServiceMessageSender();
	}

	@Test
	void noMoreExpectedConnections() {

		assertThatExceptionOfType(AssertionError.class)
			.isThrownBy(() -> this.sender.createConnection(URI.create("http://localhost")));
	}

	@Test
	void verify() {

		assertThatExceptionOfType(AssertionError.class).isThrownBy(() -> {

			this.sender.expectNewConnection();
			this.sender.verifyConnections();
		});
	}

	@Test
	void verifyMoteThanOne() {

		assertThatExceptionOfType(AssertionError.class).isThrownBy(() -> {

			this.sender.expectNewConnection();
			this.sender.expectNewConnection();
			this.sender.createConnection(URI.create("http://localhost"));
			this.sender.verifyConnections();
		});
	}

}
