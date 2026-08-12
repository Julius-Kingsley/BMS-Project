package com.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.app.model.Account;

@Repository
public interface BankRepositoryI extends CrudRepository<Account, Long> {

}
