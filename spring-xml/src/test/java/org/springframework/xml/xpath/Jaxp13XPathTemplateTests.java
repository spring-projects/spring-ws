/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xpath;

import java.util.HashMap;
import java.util.Map;

class Jaxp13XPathTemplateTests extends AbstractXPathTemplateTests {

	@Override
	protected XPathOperations createTemplate() {

		Jaxp13XPathTemplate template = new Jaxp13XPathTemplate();
		Map<String, String> namespaces = new HashMap<>();
		namespaces.put("prefix1", "namespace1");
		namespaces.put("prefix2", "namespace2");
		template.setNamespaces(namespaces);

		return template;
	}

}
