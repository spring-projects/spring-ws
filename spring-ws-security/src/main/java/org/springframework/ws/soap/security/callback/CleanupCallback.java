/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.soap.security.callback;

import java.io.Serial;
import java.io.Serializable;

import javax.security.auth.callback.Callback;

/**
 * Underlying security services instantiate and pass a {@code CleanupCallback} to the
 * {@code handle} method of a {@code CallbackHandler} to clean up security state.
 *
 * @author Arjen Poutsma
 * @since 1.0.4
 */
public class CleanupCallback implements Callback, Serializable {

	@Serial
	private static final long serialVersionUID = 4744181820980888237L;

}
