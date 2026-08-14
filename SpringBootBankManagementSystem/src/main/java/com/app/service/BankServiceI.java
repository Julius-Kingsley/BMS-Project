package com.app.service;

import java.util.List;

import com.app.model.Account;

public interface BankServiceI {

	
	public Account addAccount(Account acc);
	
	public String withdraw(long accNo, double amount);
	
	public Account deposit(long accNo, double amount);
	
	public List<Account> getAllAccounts();
	
	public List<Account> deleteByAccount(long accNo);
	
	public Account findByAccountNo(long accNo);
}
