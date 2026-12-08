/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xpath;

import java.util.Map;

class Jaxp13XPathExpressionFactoryTests extends AbstractXPathExpressionFactoryTests {

	@Override
	protected XPathExpression createXPathExpression(String expression) {
		return Jaxp13XPathExpressionFactory.createXPathExpression(expression);
	}

	@Override
	protected XPathExpression createXPathExpression(String expression, Map<String, String> namespaces) {
		return Jaxp13XPathExpressionFactory.createXPathExpression(expression, namespaces);
	}

}
