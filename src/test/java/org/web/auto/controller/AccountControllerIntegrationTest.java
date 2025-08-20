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

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Tag("integration")
@DisplayName("Account Controller Integration Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AccountControllerIntegrationTest {

    @Autowired
    private AccountService accountService;

    private Account testAccount;

    @BeforeEach
    @DisplayName("Setup test data before each test")
    void setUp() {
        testAccount = new Account("TEST001", "TestUser", "SAVINGS", new BigDecimal("1000.00"));
        System.out.println(">>> Setting up test for: " + testAccount.getName());
    }

    @AfterEach
    @DisplayName("Cleanup after each test")
    void tearDown() {
        System.out.println(">>> Cleaning up test resources");
        testAccount = null;
    }

    @Test
    @Order(1)
    @DisplayName("Should retrieve all accounts successfully")
    void testGetAllAccounts() {
        var accounts = accountService.getAllAccounts();
        assertNotNull(accounts);
        assertTrue(accounts.size() >= 2);
    }

    @Test
    @Order(2)
    @DisplayName("Should retrieve account by ID successfully")
    void testGetAccountById() {
        var account = accountService.getAccountById(1L);
        assertNotNull(account);
        assertEquals("Alice", account.getName());
    }

    @Test
    @Order(3)
    @DisplayName("Should add a new account successfully")
    void testAddAccount() {
        Account newAccount = new Account("ACC1011", "David", "MONEY_MARKET", new BigDecimal("7500.00"));
        Account saved = accountService.addAccount(newAccount);

        assertNotNull(saved);
        assertEquals("David", saved.getName());
        assertNotNull(saved.getId());
    }

    @Test
    @Order(4)
    @DisplayName("Should add account and retrieve it by ID")
    void testAddAccountAndRetrieve() {
        Account newAccount = new Account("ACC1012", "Eve", "INVESTMENT", new BigDecimal("10000.00"));
        Account saved = accountService.addAccount(newAccount);

        assertNotNull(saved);
        Long createdId = Long.valueOf(saved.getId());

        Account retrieved = accountService.getAccountById(createdId);
        assertNotNull(retrieved);
        assertEquals("Eve", retrieved.getName());
        assertEquals(new BigDecimal("10000.00"), retrieved.getBalance());
    }

    @Test
    @Order(5)
    @DisplayName("Should save account with different types")
    void testAccountWithDifferentTypes() {
        Account savingsAccount = new Account("ACC1013", "Frank", "SAVINGS", new BigDecimal("15000.00"));
        Account saved = accountService.addAccount(savingsAccount);

        assertEquals("SAVINGS", saved.getType());
        assertEquals(new BigDecimal("15000.00"), saved.getBalance());
    }
}
