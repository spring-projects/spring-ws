/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.axiom;

import org.springframework.ws.soap.SoapBody;
import org.springframework.ws.soap.SoapVersion;
import org.springframework.ws.soap.soap12.AbstractSoap12BodyTests;

public class AxiomSoap12NonCachingBodyTests extends AbstractSoap12BodyTests {

	@Override
	protected SoapBody createSoapBody() {

		AxiomSoapMessageFactory messageFactory = new AxiomSoapMessageFactory();
		messageFactory.setPayloadCaching(false);
		messageFactory.setSoapVersion(SoapVersion.SOAP_12);

		AxiomSoapMessage axiomSoapMessage = messageFactory.createWebServiceMessage();

		return axiomSoapMessage.getSoapBody();
	}

}
