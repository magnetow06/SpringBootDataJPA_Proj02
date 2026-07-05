package com.nt.service;

import com.nt.dto.AccountDto;

public interface IAccountService {
	
	AccountDto createAccount(AccountDto accountDto);
	AccountDto getAccountById(Long id);
	AccountDto deposite(Long id, double amount);

}
