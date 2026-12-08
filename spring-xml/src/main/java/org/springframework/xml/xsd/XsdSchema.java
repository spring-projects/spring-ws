/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xsd;

import javax.xml.transform.Source;

import org.springframework.xml.validation.XmlValidator;

/**
 * Represents an abstraction for XSD schemas.
 *
 * @author Mark LaFond
 * @author Arjen Poutsma
 * @since 1.5.0
 */
public interface XsdSchema {

	/**
	 * Returns the target namespace of this schema.
	 * @return the target namespace
	 */
	String getTargetNamespace();

	/**
	 * Returns the {@link Source} of the schema.
	 * @return the source of this XSD schema
	 */
	Source getSource();

	/**
	 * Creates a {@link XmlValidator} based on the schema.
	 * @return a validator for this schema
	 */
	XmlValidator createValidator();

}
