package org.web.auto.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.mockito.Mockito;
import org.web.auto.model.Account;
import org.web.auto.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Tag("unit")
@DisplayName("Account Service Unit Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AccountServiceTest {

    private AccountRepository repository;
    private AccountService service;

    @BeforeEach
    @DisplayName("Initialize mocks and service before each test")
    void setUp() {
        repository = mock(AccountRepository.class);
        service = new AccountService(repository);
        System.out.println(">>> Setting up AccountService test with mocked repository");
    }

    @AfterEach
    @DisplayName("Cleanup mocks and service after each test")
    void tearDown() {
        System.out.println(">>> Cleaning up AccountService test resources");
        Mockito.reset(repository);
    }

    @Test
    @Order(1)
    @DisplayName("Should retrieve all accounts from repository")
    void testGetAllAccounts() {
        when(repository.findAll()).thenReturn(List.of(
                new Account("ACC1001", "Alice", "SAVINGS", new BigDecimal("5000.00")),
                new Account("ACC1002", "Bob", "CHECKING", new BigDecimal("2000.00"))
        ));

        var accounts = service.getAllAccounts();

        assertEquals(2, accounts.size());
        assertEquals("Alice", accounts.get(0).getName());
        verify(repository, times(1)).findAll();
    }

    @Test
    @Order(2)
    @DisplayName("Should add and save account to repository")
    void testAddAccount() {
        Account acc = new Account("ACC1003", "Charlie", "SAVINGS", new BigDecimal("3000.00"));
        when(repository.save(acc)).thenReturn(acc);

        Account saved = service.addAccount(acc);

        assertNotNull(saved);
        assertEquals("Charlie", saved.getName());
        verify(repository, times(1)).save(acc);
    }

    @Test
    @Order(3)
    @DisplayName("Should retrieve account by ID from repository")
    void testGetAccountById() {
        Account acc = new Account("ACC1001", "Alice", "SAVINGS", new BigDecimal("5000.00"));
        when(repository.findById(1)).thenReturn(Optional.of(acc));

        Account found = service.getAccountById(1L);

        assertNotNull(found);
        assertEquals("Alice", found.getName());
        verify(repository, times(1)).findById(1);
    }

    @Test
    @Order(4)
    @DisplayName("Should return null when account not found by ID")
    void testGetAccountByIdNotFound() {
        when(repository.findById(999)).thenReturn(Optional.empty());

        Account found = service.getAccountById(999L);

        assertNull(found);
        verify(repository, times(1)).findById(999);
    }

    @Test
    @Order(5)
    @DisplayName("Should handle empty account list")
    void testGetAllAccountsEmpty() {
        when(repository.findAll()).thenReturn(List.of());

        var accounts = service.getAllAccounts();

        assertTrue(accounts.isEmpty());
        verify(repository, times(1)).findAll();
    }
}
