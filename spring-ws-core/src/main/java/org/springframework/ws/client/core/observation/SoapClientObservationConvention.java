/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.client.core.observation;

import io.micrometer.observation.Observation.Context;
import io.micrometer.observation.ObservationConvention;

/**
 * {@link ObservationConvention} for
 * {@link SoapClientObservationDocumentation#SOAP_CLIENT_REQUESTS SOAP client requests}.
 *
 * @author Stephane Nicoll
 * @since 5.1.0
 */
public interface SoapClientObservationConvention extends ObservationConvention<SoapClientObservationContext> {

	@Override
	default boolean supportsContext(Context context) {
		return context instanceof SoapClientObservationContext;
	}

}
