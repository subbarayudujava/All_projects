package com.nt.service;

import com.nt.entity.BalanceEntity;

public interface BalanceService {

	public Double getBalanace();

	// public String insertAmount(Double amount);

	public void depositAmount(Integer amount);

	public void withdraAmount(Integer id, Double double1);

	public Boolean verifyPin(Integer pinNo);

	public String insertAcoountDetails(BalanceEntity entity);

}
