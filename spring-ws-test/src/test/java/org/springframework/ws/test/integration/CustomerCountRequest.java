/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.integration;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(namespace = "http://springframework.org/spring-ws")
public class CustomerCountRequest {

	private String customerName;

	@XmlElement(namespace = "http://springframework.org/spring-ws")
	public String getCustomerName() {
		return this.customerName;
	}

	public void setCustomerName(String name) {
		this.customerName = name;
	}

}
