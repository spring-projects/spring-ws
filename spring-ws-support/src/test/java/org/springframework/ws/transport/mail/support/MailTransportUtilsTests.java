/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.transport.mail.support;

import java.net.URI;

import jakarta.mail.URLName;
import jakarta.mail.internet.InternetAddress;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MailTransportUtilsTests {

	@Test
	void testToPasswordProtectedString() {

		URLName name = new URLName("imap://john:secret@imap.example.com/INBOX");
		String result = MailTransportUtils.toPasswordProtectedString(name);

		assertThat(result.indexOf("secret")).isEqualTo(-1);
	}

	@Test
	void testGetTo() throws Exception {

		URI uri = new URI("mailto:infobot@example.com?subject=current-issue");
		InternetAddress to = MailTransportUtils.getTo(uri);

		assertThat(to).isEqualTo(new InternetAddress("infobot@example.com"));

		uri = new URI("mailto:infobot@example.com");
		to = MailTransportUtils.getTo(uri);

		assertThat(to).isEqualTo(new InternetAddress("infobot@example.com"));
	}

	@Test
	void testGetSubject() throws Exception {

		URI uri = new URI("mailto:infobot@example.com?subject=current-issue");
		String subject = MailTransportUtils.getSubject(uri);

		assertThat(subject).isEqualTo("current-issue");

		uri = new URI("mailto:infobot@example.com");
		subject = MailTransportUtils.getSubject(uri);

		assertThat(subject).isNull();
	}

}
