package com.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Account;
import com.app.repository.BankRepositoryI;

@Service
public class BankService implements BankServiceI {
	@Autowired
	private BankRepositoryI bri;

	@Override
	public Account addAccount(Account acc) {
		Account save = bri.save(acc);

		return save;
	}

	@Override
	public String withdraw(long accNo, double amount) {

		Optional<Account> op = bri.findById(accNo);

		if (op.isPresent()) {
			Account account = op.get();

			if (account.getBalance() < amount) {
				return "Insufficient balance";
			}

			double balance = account.getBalance();

			double withdraw = balance - amount;

			account.setBalance(withdraw);

			bri.save(account);

			return "Withdrawal successful";
		}

		return "Account not found";
	}

	@Override
	public Account deposit(long accNo, double amount)
	{
		Optional<Account> op = bri.findById(accNo);
		
		if(op.isPresent())
		{
			Account account = op.get();
			
			double balance = account.getBalance();

			double deposit = balance + amount;
			
			account.setBalance(deposit);
			
			bri.save(account);
			
			return account;
		}
		
		return null;
	}
	
	@Override
	public List<Account> getAllAccounts() 
	{
		List<Account> all = (List<Account>) bri.findAll();
		
		return all;
	}
	

	@Override
	public List<Account> deleteByAccount(long accNo) 
	{
		bri.deleteById(accNo);
		
		List<Account> all = (List<Account>) bri.findAll();
		
		return all;
	}

	@Override
	public Account findByAccountNo(long accNo) 
	{
		Optional<Account> op = bri.findById(accNo);
		
		if(op.isPresent())
		{
			Account account = op.get();
			
			return account;
		}
		
		return null;
	}

	

}
