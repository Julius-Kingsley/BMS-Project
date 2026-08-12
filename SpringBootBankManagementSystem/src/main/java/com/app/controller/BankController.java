package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Account;
import com.app.service.BankServiceI;

@RestController
public class BankController {

	@Autowired
	private BankServiceI bsi;
	 
	 
	@PostMapping("/add")
	public Account addAccount(@RequestBody Account acc)
	{
		Account account = bsi.addAccount(acc);
		
		return account;
	}
	
	
	@PutMapping("/withdraw/{acc}/{amount}")
	public String withdraw(@PathVariable("acc") long accNo, @PathVariable("amount") double amount)
	{
		
		String str = bsi.withdraw(accNo, amount);
		
		return str;
		
	}
	
	@PutMapping("/deposit/{acc}/{amount}")
	public Account deposit(@PathVariable("acc") long accNo, @PathVariable("amount") double amount)
	{
		
		Account deposit = bsi.deposit(accNo, amount);
		
		return deposit;
		
	}
}
