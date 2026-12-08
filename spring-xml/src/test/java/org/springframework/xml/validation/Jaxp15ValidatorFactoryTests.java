/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.validation;

import java.io.IOException;

import org.springframework.core.io.Resource;

class Jaxp15ValidatorFactoryTests extends AbstractValidatorFactoryTests {

	@Override
	protected XmlValidator createValidator(Resource[] schemaResources, String schemaLanguage) throws IOException {
		return Jaxp15ValidatorFactory.createValidator(schemaResources, schemaLanguage);
	}

}
