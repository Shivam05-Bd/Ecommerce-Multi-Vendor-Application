package com.yaksh.controller;

import com.yaksh.Exception.SellerException;
import com.yaksh.Service.SellerService;
import com.yaksh.Service.TransactionService;
import com.yaksh.model.Seller;
import com.yaksh.model.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transactions") // FIXED: 'transaction' ko 'transactions' kar diya (Standard practice)
public class TransactionController {

    private final TransactionService transactionService;
    private final SellerService sellerService;

    // 1. Sirf logged-in Seller ki transactions ke liye
    @GetMapping("/seller") // FIXED: Path add kiya taaki unique rahe
    public ResponseEntity<List<Transaction>> getTransactionBySeller(
            @RequestHeader("Authorization") String jwt) throws Exception {

        Seller seller = sellerService.getSellerProfile(jwt);
        // Note: Make sure 'getTransactionSelllerId' spelling is correct in your Service
        List<Transaction> transactions = transactionService.getTransactionSelllerId(seller);
        return ResponseEntity.ok(transactions);
    }

    // 2. Admin ke liye (Saari transactions)
    @GetMapping // Ye base path (/api/transactions) par kaam karega
    public ResponseEntity<List<Transaction>> getAllTransactions(){
        List<Transaction> transactions = transactionService.getAllTransaction();
        return ResponseEntity.ok(transactions);
    }
}