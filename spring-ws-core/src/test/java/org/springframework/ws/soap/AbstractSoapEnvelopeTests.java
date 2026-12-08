/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public abstract class AbstractSoapEnvelopeTests extends AbstractSoapElementTests {

	protected SoapEnvelope soapEnvelope;

	@Override
	protected final SoapElement createSoapElement() throws Exception {

		this.soapEnvelope = createSoapEnvelope();
		return this.soapEnvelope;
	}

	protected abstract SoapEnvelope createSoapEnvelope() throws Exception;

	@Test
	void testGetHeader() {

		SoapHeader header = this.soapEnvelope.getHeader();

		assertThat(header).isNotNull();
	}

	@Test
	void testGetBody() {

		SoapBody body = this.soapEnvelope.getBody();

		assertThat(body).isNotNull();
	}

}
