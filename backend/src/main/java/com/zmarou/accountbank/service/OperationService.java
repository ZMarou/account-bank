package com.zmarou.accountbank.service;

import com.zmarou.accountbank.dto.AccountDTO;
import com.zmarou.accountbank.dto.OperationParamDTO;
import com.zmarou.accountbank.exception.BusinessException;

public interface OperationService {

	AccountDTO saveMoney(OperationParamDTO operationParamDTO) throws BusinessException;

	AccountDTO retrieveMoney(OperationParamDTO operationParamDTO) throws BusinessException;

}
