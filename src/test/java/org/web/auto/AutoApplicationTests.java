package org.web.auto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Tag("smoke")
@DisplayName("Auto Application Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AutoApplicationTests {

	@Autowired
	private ApplicationContext applicationContext;

	@BeforeAll
	@DisplayName("Initialize test suite")
	static void setUpAll() {
		System.out.println(">>> Starting Auto Application Test Suite");
	}

	@BeforeEach
	@DisplayName("Setup before each test")
	void setUp() {
		System.out.println(">>> Running application context test");
	}

	@AfterEach
	@DisplayName("Cleanup after each test")
	void tearDown() {
		System.out.println(">>> Completed application context test");
	}

	@Test
	@Order(1)
	@DisplayName("Should load application context successfully")
	void contextLoads() {
		assertNotNull(applicationContext);
	}

	@Test
	@Order(2)
	@DisplayName("Should contain all required beans")
	void applicationContextContainsRequiredBeans() {
		assertNotNull(applicationContext.getBean("accountController"));
		assertNotNull(applicationContext.getBean("accountService"));
		assertNotNull(applicationContext.getBean("accountRepository"));
	}

	@Test
	@Order(3)
	@DisplayName("Should initialize data loader bean")
	void dataLoaderBeanExists() {
		assertNotNull(applicationContext.getBean("dataLoader"));
	}

	@Test
	@Order(4)
	@DisplayName("Should have transaction repository bean")
	void transactionRepositoryBeanExists() {
		assertNotNull(applicationContext.getBean("transactionRepository"));
	}

	@Test
	@Order(5)
	@DisplayName("Should have web controller bean")
	void webControllerBeanExists() {
		assertNotNull(applicationContext.getBean("webController"));
	}

	@Test
	@Order(5)
	@DisplayName("Should have security configuration bean")
	void securityConfigBeanExists() {
		assertNotNull(applicationContext.getBean("securityConfig"));
	}
}
