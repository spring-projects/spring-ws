/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.validation;

import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

/**
 * Subinterface of {@link ErrorHandler} that allows the registered errors to be retrieved.
 *
 * @author Arjen Poutsma
 * @since 2.0.1
 */
public interface ValidationErrorHandler extends ErrorHandler {

	/**
	 * Returns the errors collected by this error handler.
	 * @return the errors
	 */
	SAXParseException[] getErrors();

}
