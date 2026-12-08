/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.wsdl.wsdl11;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.core.io.ClassPathResource;

import static org.assertj.core.api.Assertions.assertThat;

class SimpleWsdl11DefinitionTests {

	private SimpleWsdl11Definition definition;

	@BeforeEach
	void setUp() throws Exception {

		this.definition = new SimpleWsdl11Definition();
		this.definition.setWsdl(new ClassPathResource("complete.wsdl", getClass()));
		this.definition.afterPropertiesSet();
	}

	@Test
	void testGetSource() {
		assertThat(this.definition.getSource()).isNotNull();
	}

}
