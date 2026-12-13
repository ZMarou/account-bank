package com.zmarou.accountbank.service.impl;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zmarou.accountbank.exception.BusinessException;
import com.zmarou.accountbank.model.Account;
import com.zmarou.accountbank.model.Client;
import com.zmarou.accountbank.repository.AccountRepositry;
import com.zmarou.accountbank.repository.ClientRepository;
import com.zmarou.accountbank.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {
	
	@Autowired
	private ClientRepository clientRepository; 
	
	@Autowired
	private AccountRepositry accountRepository;

	@Override
	public long create(long idClient) throws BusinessException {
		Optional<Client> client = clientRepository.findById(idClient);
		if(!client.isPresent()) {
			throw new BusinessException("Client id not found");
		}
		Account account = new Account();
		account.setClient(client.get());
		account.setHistory(new ArrayList<>());
		account.setBalance(0);
		account.setAmountOverdraft(-200);
		Account accountCreated = accountRepository.save(account);
		return accountCreated.getId();
	}

}
