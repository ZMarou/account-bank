package com.zmarou.accountbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zmarou.accountbank.model.Operation;

@Repository
public interface OperationRepository extends JpaRepository<Operation, Long> {

}
