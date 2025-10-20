package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.ResponseBody;

import com.nt.entity.UserAccount;

@ResponseBody
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
	
	//UserAccount findByUserAccountNumber(String accountNumber);
	
	UserAccount findByAccountNumber(String accountNumber);

}
