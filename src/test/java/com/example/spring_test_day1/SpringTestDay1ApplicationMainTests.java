package com.example.spring_test_day1;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
class SpringTestDay1ApplicationMainTests {

	@Test
	void mainMethodRunsWithoutException() {
		assertDoesNotThrow(
			() -> SpringTestDay1Application.main(new String[]{}),
			"Main method should run without throwing an exception"
		);
	}
}
