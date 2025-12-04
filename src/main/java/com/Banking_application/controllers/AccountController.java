package com.Banking_application.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Banking_application.dtos.AccountDto;
import com.Banking_application.entities.Account;
import com.Banking_application.service.AccountService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/accounts")
public class AccountController {

	@Autowired
	private AccountService accountService;
	
	@PostMapping("/")
	public ResponseEntity<Account>saveAccount(@RequestBody AccountDto accountDto){
		
		Account account = new Account();
		account.setName(accountDto.getName());
		account.setEmail(accountDto.getEmail());
		account.setMob_no(accountDto.getMob_no());
		account.setAmount(accountDto.getAmount());
		account.setAccount_no(accountDto.getAccount_no());
		
		Account saveAccount = accountService.saveAccount(account);
		
		return new ResponseEntity<>(saveAccount,HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Account>> GetAllAccounts() {

	    List<Account> account = accountService.GetAllAccounts();
	    
	    if(account == null) {
	        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }
	    
	    return new ResponseEntity<>(account, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Account>GetAccountsById(@PathVariable("id")int id){
		
		Account account = accountService.GetAccountById(id);
		if(account == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(account,HttpStatus.FOUND);
	}
	
	@PutMapping("/{id}/deposite")
	public ResponseEntity<Account>DepositeBalance(@PathVariable("id")int id, @RequestBody AccountDto accountDto){
		
		Account account = accountService.GetAccountById(id);
		if(account == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		double updatedBalance = account.getAmount() + accountDto.getAmount();
		account.setAmount(updatedBalance);
		
		Account updateAccount = accountService.saveAccount(account);
		
		return new ResponseEntity<>(updateAccount,HttpStatus.OK);
		
	}
	
	@PutMapping("/{id}/withdraw")
	public ResponseEntity<Account>WithdrawBalance(@PathVariable("id")int id, @RequestBody AccountDto accountDto){
		
		Account account = accountService.GetAccountById(id);
		if(account == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		double updatedBalance = account.getAmount() - accountDto.getAmount();
		account.setAmount(updatedBalance);
		
		Account updateAccount = accountService.saveAccount(account);
		
		return new ResponseEntity<>(updateAccount,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Account>DeleteAccount(@PathVariable("id")int id){
		
		Account account = accountService.GetAccountById(id);
		if(account == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		accountService.DeleteAccount(id);
		
		return new ResponseEntity<>(HttpStatus.MOVED_PERMANENTLY);
		
	}
	
	
}
