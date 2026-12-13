package com.zmarou.accountbank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zmarou.accountbank.model.History;

@Repository
public interface HistoryRepository extends JpaRepository<History, Long> {

	List<History> findByAccountId(long idAccount);
}
