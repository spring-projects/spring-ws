/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.addressing.server;

import org.springframework.ws.soap.addressing.version.Addressing200408;
import org.springframework.ws.soap.addressing.version.AddressingVersion;

class AddressingInterceptor200408Tests extends AbstractAddressingInterceptorTests {

	@Override
	protected AddressingVersion getVersion() {
		return new Addressing200408();
	}

	@Override
	protected String getTestPath() {
		return "200408";
	}

	@Override
	public void testNoneReplyTo() {
		// This version of the spec does not have none addresses
	}

}
