package com.retailer.rewards.calculator.repository;

import com.retailer.rewards.calculator.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;


public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByCustomerId(Long id);
    List<Transaction> findByCustomerNameIgnoreCase(String customerName);
    List<Transaction> findByTransactionDateBetween(LocalDate start, LocalDate end);
    List<Transaction> findByCustomerIdAndTransactionDateBetween(Long customerId, LocalDate start, LocalDate end);
}
