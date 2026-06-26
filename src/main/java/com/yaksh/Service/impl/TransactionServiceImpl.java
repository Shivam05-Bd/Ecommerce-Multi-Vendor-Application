//package com.yaksh.Service.impl;
//
//import com.yaksh.Service.SellerReportService;
//import com.yaksh.Service.TransactionService;
//import com.yaksh.model.Order;
//import com.yaksh.model.Seller;
//import com.yaksh.model.Transaction;
//import com.yaksh.repository.SellerRepository;
//import com.yaksh.repository.TransactionRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//
//@Service
//@RequiredArgsConstructor
//public class TransactionServiceImpl implements TransactionService {
//
//    private final TransactionRepository transactionRepository;
//    private final SellerRepository sellerRepository;
//    @Override
//    public Transaction createTransaction(Order order) {
//        Seller seller = sellerRepository.findById(order.getSellerId().get());
//
//        Transaction transaction = new Transaction();
//        transaction.setSeller(seller);
//        transaction.setCustomer(order.getUser());
//        transaction.setOrder(order);
//        return transactionRepository.save(transaction);
//    }
//
//    @Override
//    public List<Transaction> getTransactionSelllerId(Seller seller) {
//        return transactionRepository.findSellerById(seller.getId());
//    }
//
//    @Override
//    public List<Transaction> getAllTransaction() {
//        return transactionRepository.findAll();
//    }
//}


package com.yaksh.Service.impl;

import com.yaksh.Service.SellerReportService;
import com.yaksh.Service.TransactionService;
import com.yaksh.model.Order;
import com.yaksh.model.Seller;
import com.yaksh.model.Transaction;
import com.yaksh.repository.SellerRepository;
import com.yaksh.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final SellerRepository sellerRepository;

    @Override
    public Transaction createTransaction(Order order) {
        // FIX 1: order.getSellerId() ke baad se .get() hata diya kyunki sellerId Long hai.
        // FIX 2: findById hamesha Optional deta hai, isliye .orElseThrow ya .orElse(null) use karein.
        Seller seller = sellerRepository.findById(order.getSellerId())
                .orElseThrow(() -> new RuntimeException("Seller not found with id: " + order.getSellerId()));

        Transaction transaction = new Transaction();
        transaction.setSeller(seller);
        transaction.setCustomer(order.getUser());
        transaction.setOrder(order);

        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getTransactionSelllerId(Seller seller) {
        // Make sure repository method name is correct (usually findBySellerId)
        return transactionRepository.findSellerById(seller.getId());
    }

    @Override
    public List<Transaction> getAllTransaction() {
        return transactionRepository.findAll();
    }
}