
package com.eurekaserver;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EurekaServerApplicationTests {

	@Test
	void contextLoads() {
	}

}








/*
package com.eurekaserver;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = {
  // turn the client ON in tests
  "eureka.client.enabled=true",
  "eureka.client.register-with-eureka=true",
  "eureka.client.fetch-registry=true",
  "spring.cloud.service-registry.auto-registration.enabled=true",

  // point the client to the in-JVM server using the random port
  "eureka.client.serviceUrl.defaultZone=http://localhost:${local.server.port}/eureka/"
})
class EurekaServerApplicationTests {

  @Test
  void contextLoads() {
    // if the context loads, the embedded Eureka server started and the client registered successfully
  }
}
*/