package com.zmarou.accountbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zmarou.accountbank.model.Account;

@Repository
public interface AccountRepositry extends JpaRepository<Account, Long> {

}
