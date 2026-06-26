package com.yaksh.repository;

import com.yaksh.model.SellerReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerReportRepository extends JpaRepository<SellerReport, Long> {

    // Agar SellerReport entity ke andar 'seller' field hai, toh ye query aise hogi:
    SellerReport findBySellerId(Long sellerId);


}