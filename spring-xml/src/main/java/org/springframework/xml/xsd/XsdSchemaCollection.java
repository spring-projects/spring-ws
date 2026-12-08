/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xsd;

import org.springframework.xml.validation.XmlValidator;

/**
 * Represents an abstraction for a collection of XSD schemas.
 *
 * @author Arjen Poutsma
 * @since 1.5.0
 */
public interface XsdSchemaCollection {

	/**
	 * Returns all schemas contained in this collection.
	 * @return the schemas contained in this collection
	 */
	XsdSchema[] getXsdSchemas();

	/**
	 * Creates a {@link XmlValidator} based on the schemas contained in this collection.
	 * @return a validator for this collection
	 */
	XmlValidator createValidator();

}
