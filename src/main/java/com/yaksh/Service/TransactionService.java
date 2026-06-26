package com.yaksh.Service;

import com.yaksh.model.Order;
import com.yaksh.model.Seller;
import com.yaksh.model.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction createTransaction(Order order);
    List<Transaction> getTransactionSelllerId(Seller seller);

    List<Transaction> getAllTransaction();
}
