package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Account;

public interface AccountRepo extends JpaRepository<Account, Long> {

}
