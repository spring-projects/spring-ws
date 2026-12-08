/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.client.core;

import org.springframework.ws.soap.SoapMessageFactory;
import org.springframework.ws.soap.SoapVersion;
import org.springframework.ws.soap.axiom.AxiomSoapMessageFactory;

/**
 * @author Arjen Poutsma
 */
public class AxiomNonStreamingSoap12WebServiceTemplateIntegrationTests
		extends AbstractSoap12WebServiceTemplateIntegrationTests {

	@Override
	public SoapMessageFactory createMessageFactory() {

		AxiomSoapMessageFactory messageFactory = new AxiomSoapMessageFactory();
		messageFactory.setSoapVersion(SoapVersion.SOAP_12);
		return messageFactory;
	}

}
