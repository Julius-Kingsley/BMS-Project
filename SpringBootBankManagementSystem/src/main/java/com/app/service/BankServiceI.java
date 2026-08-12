package com.app.service;

import com.app.model.Account;

public interface BankServiceI {

	
	public Account addAccount(Account acc);
	
	public String withdraw(long accNo, double amount);
	
	public Account deposit(long accNo, double amount);
}
