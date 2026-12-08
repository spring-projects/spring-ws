/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.xml.xpath;

/**
 * Exception throws when a XPath expression cannot be parsed.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 */
@SuppressWarnings("serial")
public class XPathParseException extends XPathException {

	/**
	 * Constructs a new instance of the {@code XPathParseException} with the specific
	 * detail message.
	 * @param message the detail message
	 */
	public XPathParseException(String message) {
		super(message);
	}

	/**
	 * Constructs a new instance of the {@code XPathParseException} with the specific
	 * detail message and exception.
	 * @param message the detail message
	 * @param throwable the wrapped exception
	 */
	public XPathParseException(String message, Throwable throwable) {
		super(message, throwable);
	}

}
