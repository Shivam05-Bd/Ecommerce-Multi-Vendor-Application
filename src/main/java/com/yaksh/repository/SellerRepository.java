//package com.yaksh.repository;
//
//import com.yaksh.model.Seller;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface SellerRipository extends JpaRepository<Seller,Long>{
//
//    Seller findByEmail(String email);
//}


package com.yaksh.repository;

import com.yaksh.domain.AccountStatus;
import com.yaksh.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {
    Seller findByEmail(String email);

    List<Seller> findByAccountStatus(AccountStatus status);
}
