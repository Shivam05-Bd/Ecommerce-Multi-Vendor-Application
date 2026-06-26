package com.yaksh.domain;


import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public enum USER_ROLE {
    //ROLE_ADMIN,
    //ROLE_CUSTOMER,
    //ROLE_SELLER

    ROLE_CUSTOMER, // Index 0
    ROLE_SELLER,   // Index 1
    ROLE_ADMIN
}
