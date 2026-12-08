/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.client.integration;

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.test.integration.CustomerCountRequest;
import org.springframework.ws.test.integration.CustomerCountResponse;

public class CustomerClient extends WebServiceGatewaySupport {

	public int getCustomerCount() {
		CustomerCountRequest request = new CustomerCountRequest();
		request.setCustomerName("John Doe");

		CustomerCountResponse response = (CustomerCountResponse) getWebServiceTemplate().marshalSendAndReceive(request);
		return response.getCustomerCount();
	}

}
