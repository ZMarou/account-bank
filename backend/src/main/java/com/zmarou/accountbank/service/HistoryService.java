package com.zmarou.accountbank.service;

import java.util.List;

import com.zmarou.accountbank.dto.HistoryDTO;
import com.zmarou.accountbank.exception.BusinessException;

public interface HistoryService {

	List<HistoryDTO> showHistory (long idClient, long idAccount) throws BusinessException;

}
