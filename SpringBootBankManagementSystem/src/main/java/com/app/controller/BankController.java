package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
	
	@GetMapping("/getAll")
	public List<Account> getAllAccounts() 
	{
		List<Account> list = bsi.getAllAccounts();
		
		return list;
		
	}
	
	@DeleteMapping("/delete/{acc}")
	public List<Account> deleteByAccount(@PathVariable("acc") long accNo)
	{
		
		List<Account> list = bsi.deleteByAccount(accNo);
		
		return list;
		
	}
	
	
	@GetMapping("/findId/{acc}")
	public Account findByAccountNo(@PathVariable("acc") long accNo)
	{
		Account account = bsi.findByAccountNo(accNo);
		
		return account;
		
	}
}
