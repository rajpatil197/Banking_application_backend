package com.Banking_application.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Banking_application.entities.Account;
import com.Banking_application.repositories.AccountRepo;
import com.Banking_application.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	private AccountRepo accountRepo;
	
	@Override
	public Account saveAccount(Account account) {
		// TODO Auto-generated method stub
		return accountRepo.save(account);
	}

	@Override
	public List<Account> GetAllAccounts() {
		// TODO Auto-generated method stub
		return accountRepo.findAll();
	}

	@Override
	public Account GetAccountById(int id) {
		// TODO Auto-generated method stub
		return accountRepo.findById(id).orElse(null);
	}

	@Override
	public void DeleteAccount(int id) {
		// TODO Auto-generated method stub
		accountRepo.deleteById(id);
	}

}
