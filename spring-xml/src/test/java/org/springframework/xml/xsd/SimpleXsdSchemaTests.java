/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xsd;

import org.junit.jupiter.api.Test;

import org.springframework.core.io.Resource;

import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

class SimpleXsdSchemaTests extends AbstractXsdSchemaTests {

	@Override
	protected XsdSchema createSchema(Resource resource) throws Exception {

		SimpleXsdSchema schema = new SimpleXsdSchema(resource);
		schema.afterPropertiesSet();

		return schema;
	}

	@Test
	void testBareXsdSchema() {
		assertThatIllegalStateException().isThrownBy(() -> new SimpleXsdSchema().toString());
	}

}
