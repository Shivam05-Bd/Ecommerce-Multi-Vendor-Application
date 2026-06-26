package com.yaksh.model;


import jakarta.persistence.Embedded;
import lombok.Data;
//import org.hibernate.query.sql.internal.ParameterRecognizerImpl;

@Data
public class BankDetails {

    //private String BusinessName;
    private String accountNumber;

    private String accountHolderName;

    //private String bankName;

    private String ifscCode;

    }

