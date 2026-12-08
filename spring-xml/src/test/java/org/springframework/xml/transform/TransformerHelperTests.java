/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.transform;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.xmlunit.assertj.XmlAssert.assertThat;

class TransformerHelperTests {

	private TransformerHelper helper;

	private Transformer transformer;

	@BeforeEach
	void setUp() {

		this.helper = new TransformerHelper();
		this.transformer = mock(Transformer.class);
	}

	@Test
	void defaultTransformerFactory() throws TransformerException {

		String xml = "<root xmlns='http://springframework.org/spring-ws'><child>text</child></root>";
		Source source = new StringSource(xml);
		Result result = new StringResult();

		this.helper.transform(source, result);

		assertThat(result.toString()).and(xml).ignoreWhitespace().areIdentical();
	}

}
