package com.shubhamshinde.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhamshinde.bankapp.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

	Account save(Account account);

}
