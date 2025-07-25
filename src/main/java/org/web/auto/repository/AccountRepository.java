package org.web.auto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.web.auto.model.Account;

public interface AccountRepository extends JpaRepository<Account, Integer> {
}
