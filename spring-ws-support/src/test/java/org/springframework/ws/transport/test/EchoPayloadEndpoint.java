/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport.test;

import javax.xml.transform.Source;

import org.springframework.ws.server.endpoint.PayloadEndpoint;

public class EchoPayloadEndpoint implements PayloadEndpoint {

	@Override
	public Source invoke(Source request) {
		return request;
	}

}
