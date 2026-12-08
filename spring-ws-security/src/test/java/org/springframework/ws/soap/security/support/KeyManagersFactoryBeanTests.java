/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.security.support;

import javax.net.ssl.KeyManager;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class KeyManagersFactoryBeanTests {

	@Test
	void defaults() throws Exception {

		KeyManagersFactoryBean factoryBean = new KeyManagersFactoryBean();
		factoryBean.afterPropertiesSet();
		KeyManager[] keyManagers = factoryBean.getObject();

		assertThat(keyManagers).isNotNull();
		assertThat(keyManagers).hasSize(1);
	}

	@Test
	void algorithm() throws Exception {

		KeyManagersFactoryBean factoryBean = new KeyManagersFactoryBean();
		factoryBean.setAlgorithm("PKIX");
		factoryBean.afterPropertiesSet();
		KeyManager[] keyManagers = factoryBean.getObject();

		assertThat(keyManagers).isNotNull();
		assertThat(keyManagers).hasSize(1);
	}

}
