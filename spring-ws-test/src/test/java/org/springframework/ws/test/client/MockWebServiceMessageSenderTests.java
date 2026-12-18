/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.client;

import java.net.URI;

import jakarta.xml.soap.MessageFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.springframework.ws.test.client.RequestMatchers.anything;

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

			this.sender.expect(ExpectedCount.once());
			this.sender.verifyConnections();
		});
	}

	@Test
	void verifyMoteThanOne() throws Exception {
		this.sender.expect(ExpectedCount.once()).andExpect(anything());
		this.sender.expect(ExpectedCount.once()).andExpect(anything());
		this.sender.createConnection(URI.create("http://localhost"))
			.send(new SaajSoapMessageFactory(MessageFactory.newInstance()).createWebServiceMessage());

		assertThatExceptionOfType(AssertionError.class).isThrownBy(this.sender::verifyConnections);
	}

}
