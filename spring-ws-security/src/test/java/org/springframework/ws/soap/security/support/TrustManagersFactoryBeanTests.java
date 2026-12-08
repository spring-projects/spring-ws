/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.security.support;

import javax.net.ssl.TrustManager;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TrustManagersFactoryBeanTests {

	@Test
	void defaults() throws Exception {

		TrustManagersFactoryBean factoryBean = new TrustManagersFactoryBean();
		factoryBean.afterPropertiesSet();
		TrustManager[] trustManagers = factoryBean.getObject();

		assertThat(trustManagers).isNotNull();
		assertThat(trustManagers).hasSize(1);
	}

	@Test
	void algorithm() throws Exception {

		TrustManagersFactoryBean factoryBean = new TrustManagersFactoryBean();
		factoryBean.setAlgorithm("PKIX");
		factoryBean.afterPropertiesSet();
		TrustManager[] trustManagers = factoryBean.getObject();

		assertThat(trustManagers).isNotNull();
		assertThat(trustManagers).hasSize(1);
	}

}
