package com.example.spring_test_day1;

import javax.sql.DataSource;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class SpringTestDay1ApplicationTests {

	@Autowired
	private ApplicationContext applicationContext;

	@Test
	void contextLoads() {
		assertNotNull(applicationContext, "Application context should load successfully");
	}

	@Test
	void applicationContextContainsMainBean() {
		assertTrue(
			applicationContext.containsBean("springTestDay1Application"),
			"Context should contain the main application bean"
		);
	}

	@Test
	void dataSourceBeanIsConfigured() {
		DataSource dataSource = applicationContext.getBean(DataSource.class);
		assertNotNull(dataSource, "DataSource bean should be configured");
	}

	@Test
	void entityManagerFactoryBeanExists() {
		assertTrue(
			applicationContext.containsBean("entityManagerFactory"),
			"EntityManagerFactory bean should exist for JPA support"
		);
	}

	@Test
	void transactionManagerBeanExists() {
		assertTrue(
			applicationContext.containsBean("transactionManager"),
			"TransactionManager bean should exist for JPA support"
		);
	}
}
