/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.server.endpoint.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks an endpoint method as the handler for an incoming request. The annotation value
 * signifies the value for the request {@code SOAPAction} header that is handled by the
 * method.
 *
 * @author Arjen Poutsma
 * @since 1.0.0
 * @see org.springframework.ws.soap.server.endpoint.mapping.SoapActionAnnotationMethodEndpointMapping
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Repeatable(SoapActions.class)
public @interface SoapAction {

	/**
	 * Signifies the value for the request {@code SOAPAction} header that is handled by
	 * the method.
	 */
	String value();

}
