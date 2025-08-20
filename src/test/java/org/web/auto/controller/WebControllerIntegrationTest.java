package org.web.auto.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.web.auto.service.AccountService;
import org.web.auto.model.Account;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Tag("integration")
@DisplayName("Web Controller Integration Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class WebControllerIntegrationTest {

    @Autowired
    private AccountService accountService;

    private int initialAccountCount;

    @BeforeEach
    @DisplayName("Setup test environment before each test")
    void setUp() {
        initialAccountCount = accountService.getAllAccounts().size();
        System.out.println(">>> Starting Web Controller test with " + initialAccountCount + " existing accounts");
    }

    @AfterEach
    @DisplayName("Cleanup test environment after each test")
    void tearDown() {
        System.out.println(">>> Completed Web Controller test");
    }

    @Test
    @Order(1)
    @DisplayName("Should access all accounts from web controller")
    void testWebControllerCanAccessAccounts() {
        List<Account> accounts = accountService.getAllAccounts();
        assertNotNull(accounts);
        assertTrue(accounts.size() >= 2);
    }

    @Test
    @Order(2)
    @DisplayName("Should add account via web controller")
    void testWebControllerCanAddAccount() {
        Account newAccount = new Account("ACC1014", "Grace", "CHECKING", new BigDecimal("5500.00"));
        Account saved = accountService.addAccount(newAccount);

        assertNotNull(saved);
        assertEquals("Grace", saved.getName());
    }

    @Test
    @Order(3)
    @DisplayName("Should persist accounts in database")
    void testAccountsAreRetrievable() {
        List<Account> initialAccounts = accountService.getAllAccounts();
        int initialCount = initialAccounts.size();

        Account newAccount = new Account("ACC1015", "Henry", "SAVINGS", new BigDecimal("8000.00"));
        accountService.addAccount(newAccount);

        List<Account> updatedAccounts = accountService.getAllAccounts();
        assertEquals(initialCount + 1, updatedAccounts.size());
    }

    @Test
    @Order(4)
    @DisplayName("Should load default accounts on startup")
    void testDefaultAccountsExist() {
        List<Account> accounts = accountService.getAllAccounts();
        boolean hasAlice = accounts.stream().anyMatch(a -> "Alice".equals(a.getName()));
        boolean hasBob = accounts.stream().anyMatch(a -> "Bob".equals(a.getName()));

        assertTrue(hasAlice && hasBob, "Default accounts (Alice and Bob) should exist");
    }
}
