package com.zmarou.accountbank.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zmarou.accountbank.dto.HistoryDTO;
import com.zmarou.accountbank.exception.BusinessException;
import com.zmarou.accountbank.model.Account;
import com.zmarou.accountbank.model.History;
import com.zmarou.accountbank.model.Operation;
import com.zmarou.accountbank.repository.AccountRepositry;
import com.zmarou.accountbank.repository.HistoryRepository;
import com.zmarou.accountbank.service.HistoryService;

@Service
@Transactional
public class HistoryServiceImpl implements HistoryService {

	@Autowired
	private HistoryRepository historyRepository;

	@Autowired
	private AccountRepositry accountRepository;

	@Override
	public List<HistoryDTO> showHistory(long idClient, long idAccount) throws BusinessException {
		Optional<Account> optionalAccount = accountRepository.findById(idAccount);
		if (!optionalAccount.isPresent()) {
			throw new BusinessException("Account id not found");
		}
		Account account = optionalAccount.get();
		if (account.getClient() == null || account.getClient().getId() != idClient) {
			throw new BusinessException("Client id not matching to requested accout");
		}
		List<HistoryDTO> result = new ArrayList<>();
		List<History> histories = historyRepository.findByAccountId(idAccount);
		result = histories.stream().map(x -> new HistoryDTO(x.getId(), ((Operation) x.getOperation()).getOperationType().toString(), x.getDate(),
				((Operation) x.getOperation()).getAmount(), x.getBalance())).collect(Collectors.toList());
		return result;
	}

}
