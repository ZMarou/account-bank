package com.zmarou.accountbank.service.impl;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zmarou.accountbank.dto.ClientDTO;
import com.zmarou.accountbank.model.Client;
import com.zmarou.accountbank.repository.ClientRepository;
import com.zmarou.accountbank.service.ClientService;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {

	@Autowired
	private ClientRepository clientRepository;

	@Override
	public ClientDTO create(ClientDTO dto) {
		Client clientCreated = clientRepository.save(new Client(dto.getFirstName(), dto.getLastName(), dto.getEmail()));
		return new ClientDTO(clientCreated.getId(), clientCreated.getFirstName(), clientCreated.getLastName(),
				clientCreated.getEmail());
	}

}
