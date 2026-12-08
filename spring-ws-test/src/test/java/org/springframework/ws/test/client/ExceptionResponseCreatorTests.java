/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.test.client;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.assertThatIOException;

class ExceptionResponseCreatorTests {

	@Test
	void ioException() {

		assertThatIOException().isThrownBy(() -> {

			ExceptionResponseCreator callback = new ExceptionResponseCreator(new IOException());
			callback.createResponse(null, null, null);
		});
	}

	@Test
	void runtimeException() {

		assertThatExceptionOfType(RuntimeException.class).isThrownBy(() -> {

			ExceptionResponseCreator callback = new ExceptionResponseCreator(new RuntimeException());
			callback.createResponse(null, null, null);
		});
	}

}
