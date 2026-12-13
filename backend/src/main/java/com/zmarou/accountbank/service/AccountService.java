package com.zmarou.accountbank.service;

import com.zmarou.accountbank.exception.BusinessException;

public interface AccountService {

	long create(long idClient) throws BusinessException;

}
