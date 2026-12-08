/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.server.test;

import org.springframework.core.Ordered;
import org.springframework.ws.server.SmartEndpointInterceptor;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

/**
 * Test {@link Ordered} {@link SmartEndpointInterceptor}.
 *
 * @author Stephane Nicoll
 * @since 3.1.9
 */
public interface OrderedSmartEndpointInterceptor extends SmartEndpointInterceptor, Ordered {

	/**
	 * Create a mock {@link SmartEndpointInterceptor} that implements {@link Ordered} with
	 * the given order, indicating whether the interceptor should intercept the request.
	 * @param order the order
	 * @param shouldIntercept whether the interceptor should intercept the request
	 * @return a mock
	 */
	static SmartEndpointInterceptor mockInterceptor(int order, boolean shouldIntercept) {
		OrderedSmartEndpointInterceptor interceptor = mock(OrderedSmartEndpointInterceptor.class);
		given(interceptor.getOrder()).willReturn(order);
		given(interceptor.shouldIntercept(any(), any())).willReturn(shouldIntercept);
		return interceptor;
	}

}
