/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xpath;

import java.util.Map;

class JaxenXPathExpressionFactoryTests extends AbstractXPathExpressionFactoryTests {

	@Override
	protected XPathExpression createXPathExpression(String expression) {
		return JaxenXPathExpressionFactory.createXPathExpression(expression);
	}

	@Override
	protected XPathExpression createXPathExpression(String expression, Map<String, String> namespaces) {
		return JaxenXPathExpressionFactory.createXPathExpression(expression, namespaces);
	}

	@Override
	public void testEvaluateAsDoubleNoNamespaces() {
		// Currently not working on Jaxen 1.1 beta 8, hence the override here
	}

	@Override
	public void testEvaluateAsDoubleNamespaces() {
		// Currently not working on Jaxen 1.1 beta 8, hence the override here
	}

}
