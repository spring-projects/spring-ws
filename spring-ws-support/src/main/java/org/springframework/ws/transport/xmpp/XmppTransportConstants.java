/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport.xmpp;

import org.springframework.ws.transport.TransportConstants;

/**
 * Declares XMPP-specific transport constants.
 *
 * @author Arjen Poutsma
 * @since 2.0
 */
public interface XmppTransportConstants extends TransportConstants {

	/**
	 * The "xmpp" URI scheme.
	 */
	String XMPP_URI_SCHEME = "xmpp";

}
