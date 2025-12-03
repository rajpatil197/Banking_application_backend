package com.Banking_application.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Banking_application.entities.Account;

@Repository
public interface AccountRepo extends JpaRepository<Account, Integer> {

}
