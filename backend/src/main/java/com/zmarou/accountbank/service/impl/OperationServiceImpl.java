package com.zmarou.accountbank.service.impl;

import java.util.Date;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zmarou.accountbank.dto.AccountDTO;
import com.zmarou.accountbank.dto.OperationParamDTO;
import com.zmarou.accountbank.enums.OperationType;
import com.zmarou.accountbank.exception.BusinessException;
import com.zmarou.accountbank.model.Account;
import com.zmarou.accountbank.model.History;
import com.zmarou.accountbank.model.Operation;
import com.zmarou.accountbank.repository.AccountRepositry;
import com.zmarou.accountbank.repository.HistoryRepository;
import com.zmarou.accountbank.repository.OperationRepository;
import com.zmarou.accountbank.service.OperationService;

@Service
@Transactional
public class OperationServiceImpl implements OperationService {

    @Autowired
    private AccountRepositry accountRepository;

    @Autowired
    private HistoryRepository historyRepository;

    @Autowired
    private OperationRepository operationRepository;

    @Override
    public AccountDTO saveMoney(OperationParamDTO operationParamDTO) throws BusinessException {
        Account account = validateOperation(operationParamDTO.getIdClient(), operationParamDTO.getIdAccount(),
                operationParamDTO.getAmount());

        Operation operation = new Operation(OperationType.DEPOSIT, operationParamDTO.getAmount());
        operation = operationRepository.save(operation);

        History history = new History();
        history.setBalance(account.getBalance() + operationParamDTO.getAmount());
        history.setOperation(operation);
        history.setDate(new Date());
        history.setAccount(account);
        history = historyRepository.save(history);

        account.getHistory().add(history);
        account.setBalance(account.getBalance() + operationParamDTO.getAmount());

        account = accountRepository.save(account);
        return new AccountDTO(account.getId(), operationParamDTO.getIdClient(), account.getBalance(), account.getAmountOverdraft());
    }

    @Override
    public AccountDTO retrieveMoney(OperationParamDTO operationParamDTO) throws BusinessException {
        Account account = validateOperation(operationParamDTO.getIdClient(), operationParamDTO.getIdAccount(),
                operationParamDTO.getAmount());

        if (account.getBalance() - operationParamDTO.getAmount() < account.getAmountOverdraft()) {
            throw new BusinessException("Insufficient resource");
        }

        Operation operation = new Operation(OperationType.WITHDRAWAL, operationParamDTO.getAmount());
        operation = operationRepository.save(operation);

        History history = new History();
        history.setBalance(account.getBalance() - operationParamDTO.getAmount());
        history.setOperation(operation);
        history.setDate(new Date());
        history.setAccount(account);
        history = historyRepository.save(history);

        account.getHistory().add(history);
        account.setBalance(account.getBalance() - operationParamDTO.getAmount());

        account = accountRepository.save(account);
        return new AccountDTO(account.getId(), operationParamDTO.getIdClient(), account.getBalance(), account.getAmountOverdraft());
    }

    private Account validateOperation(long idClient, long idAccount, double amount) throws BusinessException {
        Optional<Account> optionalAccount = accountRepository.findById(idAccount);

        final Account account = optionalAccount.orElseThrow(() -> new BusinessException("Account id not found"));

        if (account.getClient() == null || account.getClient().getId() != idClient) {
            throw new BusinessException("Client id not matching to requested accout");
        }
        if (amount <= 0) {
            throw new BusinessException("The amount is incorrect");
        }
        return account;
    }

}
