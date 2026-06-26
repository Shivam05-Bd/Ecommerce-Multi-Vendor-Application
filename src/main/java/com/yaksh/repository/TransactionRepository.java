package com.yaksh.repository;

import com.yaksh.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {

    List<Transaction> findSellerById(Long sellerId);

}
