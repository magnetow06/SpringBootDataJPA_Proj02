package com.nt.service;

import org.springframework.stereotype.Service;

import com.nt.dto.AccountDto;
import com.nt.entity.Account;
import com.nt.mapper.AccountMapper;
import com.nt.repo.AccountRepo;

@Service
public class AccountServiceImpl implements IAccountService{
	
	private AccountRepo accountRepo;
	
	public AccountServiceImpl(AccountRepo accountRepo)
	{
		this.accountRepo=accountRepo;
	}
	

	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		Account account=AccountMapper.maptoAccount(accountDto);
		Account savedAccount=accountRepo.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}


	@Override
	public AccountDto getAccountById(Long id) {
		Account account =accountRepo
		.findById(id)
		.orElseThrow(()-> new RuntimeException("Account does not exist"));
		return AccountMapper.mapToAccountDto(account);
	}


	@Override
	public AccountDto deposite(Long id, double ammount) {
		Account account =accountRepo
		.findById(id)
		.orElseThrow(()-> new RuntimeException("Account does not exist"));
		
		double total=account.getBalance() + ammount;
		account.setBalance(total);
		Account savedAccount=accountRepo.save(account);
		
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}

}
