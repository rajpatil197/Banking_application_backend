package com.Banking_application.service;

import java.util.List;

import com.Banking_application.entities.Account;

public interface AccountService {

	Account saveAccount(Account account);
	List<Account> GetAllAccounts();	
	Account GetAccountById(int id);
	void DeleteAccount(int id);
}
