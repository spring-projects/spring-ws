/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws;

import java.io.IOException;
import java.io.InputStream;

import javax.xml.transform.TransformerException;
import javax.xml.transform.stream.StreamSource;

public class MockWebServiceMessageFactory implements WebServiceMessageFactory {

	@Override
	public MockWebServiceMessage createWebServiceMessage() {
		return new MockWebServiceMessage();
	}

	@Override
	public MockWebServiceMessage createWebServiceMessage(InputStream inputStream) throws IOException {

		try {
			return new MockWebServiceMessage(new StreamSource(inputStream));
		}
		catch (TransformerException ex) {
			throw new IOException(ex.getMessage());
		}
	}

}
