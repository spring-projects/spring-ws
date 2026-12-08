/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.server.integration;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.ws.test.integration.CustomerCountRequest;
import org.springframework.ws.test.integration.CustomerCountResponse;

@Endpoint
public class CustomerEndpoint {

	@ResponsePayload
	public CustomerCountResponse getCustomerCount(@RequestPayload CustomerCountRequest request) {

		CustomerCountResponse response = new CustomerCountResponse();
		response.setCustomerCount(42);
		return response;
	}

}
