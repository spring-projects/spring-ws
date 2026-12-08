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
public class AxiomStreamingSoap12WebServiceTemplateIntegrationTests
		extends AbstractSoap12WebServiceTemplateIntegrationTests {

	@Override
	public SoapMessageFactory createMessageFactory() throws Exception {
		AxiomSoapMessageFactory axiomFactory = new AxiomSoapMessageFactory();
		axiomFactory.setSoapVersion(SoapVersion.SOAP_12);
		axiomFactory.setPayloadCaching(false);
		return axiomFactory;
	}

}
