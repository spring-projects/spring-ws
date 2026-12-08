/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xsd.commons;

import org.jspecify.annotations.Nullable;

import org.springframework.xml.xsd.XsdSchemaException;

/**
 * Commons XmlSchema version of the {@link XsdSchemaException}.
 *
 * @author Arjen Poutsma
 * @since 1.5.0
 */
@SuppressWarnings("serial")
public class CommonsXsdSchemaException extends XsdSchemaException {

	public CommonsXsdSchemaException(String message) {
		super(message);
	}

	public CommonsXsdSchemaException(@Nullable String message, Throwable exception) {
		super(message, exception);
	}

}
