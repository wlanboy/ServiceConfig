package com.wlanboy.demo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.encrypt.TextEncryptor;

// Test-Keystore aus src/test/resources statt /serviceconfig/serviceconfig.jks.
// Er enthält nur einen Wegwerf-Schlüssel und dient allein diesem Test.
@SpringBootTest(properties = {
		"encrypt.key-store.location=classpath:test-keystore.jks",
		"KEYSTORE_PASSWORD=testpass",
		"KEYSTORE_SECRET=testpass"
})
class CloudConfigApplicationTests {

	@Autowired
	private TextEncryptor textEncryptor;

	@Test
	void contextLoads() {
	}

	@Test
	void encryptsAndDecryptsWithKeystore() {
		String cipher = textEncryptor.encrypt("geheim");

		assertThat(cipher).isNotEqualTo("geheim");
		assertThat(textEncryptor.decrypt(cipher)).isEqualTo("geheim");
	}

}
