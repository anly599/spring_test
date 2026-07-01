package com.example.spring_test_day1;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class WebLayerTests {

	@Autowired
	private ApplicationContext applicationContext;

	@Test
	void webApplicationContextLoads() {
		assertNotNull(applicationContext, "Web application context should load");
	}

	@Test
	void dispatcherServletIsPresent() {
		assertTrue(
			applicationContext.containsBean("dispatcherServlet"),
			"DispatcherServlet should be registered in the web context"
		);
	}

	@Test
	void requestMappingHandlerMappingIsPresent() {
		assertTrue(
			applicationContext.containsBean("requestMappingHandlerMapping"),
			"RequestMappingHandlerMapping should be configured"
		);
	}
}
