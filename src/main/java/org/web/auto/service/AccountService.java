package org.web.auto.service;

import org.springframework.stereotype.Service;
import org.web.auto.model.Account;
import org.web.auto.repository.AccountRepository;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public List<Account> getAllAccounts() {
        return repository.findAll();
    }

    public Account addAccount(Account account) {
        return repository.save(account);
    }

    public Account getAccountById(Long id) {
        if (id == null) {
            return null;
        }
        return repository.findById(Math.toIntExact(id)).orElse(null);
    }
}

