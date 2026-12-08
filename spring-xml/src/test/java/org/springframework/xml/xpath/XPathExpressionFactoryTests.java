/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xpath;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class XPathExpressionFactoryTests {

	@Test
	void testCreateXPathExpression() {

		XPathExpression expression = XPathExpressionFactory.createXPathExpression("/root");

		assertThat(expression).isNotNull();
	}

	@Test
	void testCreateEmptyXPathExpression() {
		assertThatIllegalArgumentException().isThrownBy(() -> XPathExpressionFactory.createXPathExpression(""));
	}

}
