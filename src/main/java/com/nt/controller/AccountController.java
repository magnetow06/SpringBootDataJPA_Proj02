package com.nt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.dto.AccountDto;
import com.nt.service.IAccountService;


@RestController
@RequestMapping("/api/accounts")
public class AccountController {
	
	private IAccountService accountService;

	public AccountController(IAccountService accountService) {
		this.accountService = accountService;
	}
	//Add ACCOUNT REST API
	@PostMapping
	public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto)
	{
		return new ResponseEntity<AccountDto>(accountService.createAccount(accountDto), HttpStatus.CREATED);
	}
	
	//Get Account REST API
	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id)
	{
		AccountDto accountDto=accountService.getAccountById(id);
		return ResponseEntity.ok(accountDto);
	}
	
	//Deposit REST API
	@PutMapping("/{id}/deposit")
	public ResponseEntity<AccountDto> deposit(@PathVariable  Long id,
			@RequestBody  java.util.Map<String, Double> request)
	{
		Double amount=request.get("amount");
		AccountDto accountDto=accountService.deposite(id, amount);
		return ResponseEntity.ok(accountDto);
	}
	
	
	

}
