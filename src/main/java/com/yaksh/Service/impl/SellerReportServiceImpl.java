//package com.yaksh.Service.impl;
//
//import com.yaksh.Service.SellerReportService;
//import com.yaksh.model.Seller;
//import com.yaksh.model.SellerReport;
//import com.yaksh.repository.SellerReportRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//
//@Service
//@RequiredArgsConstructor
//public class SellerReportServiceImpl implements SellerReportService {
//    private final SellerReportRepository sellerReportRepository;
//    public SellerReport getSellerReport(Seller seller) {
//        SellerReport sr = sellerReportRepository.findSellerById(seller.getId());
//
//        if(sr == null){
//            SellerReport newReport= new SellerReport();
//            newReport.setSeller(seller);
//            return sellerReportRepository.save(newReport);
//        }
//
//
//
//        return null;
//    }
//
//    @Override
//    public SellerReport getSellerReport(String sellerId) {
//        return null;
//    }
//
//    @Override
//    public SellerReport updateSellerReport(SellerReport sellerReport) {
//        return sellerReportRepository.save(sellerReport);
//    }
//}


package com.yaksh.Service.impl;

import com.yaksh.Service.SellerReportService;
import com.yaksh.model.Seller;
import com.yaksh.model.SellerReport;
import com.yaksh.repository.SellerReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SellerReportServiceImpl implements SellerReportService {

    private final SellerReportRepository sellerReportRepository;

    @Override
    public SellerReport getSellerReport(Seller seller) {
        // Repository ka sahi method use karein
        SellerReport sr = sellerReportRepository.findBySellerId(seller.getId());

        if(sr == null){
            SellerReport newReport = new SellerReport();
            newReport.setSeller(seller);
            return sellerReportRepository.save(newReport);
        }
        return sr; // Null ki jagah sr return karein
    }

    @Override
    public SellerReport getSellerReport(String sellerId) {
        // String ID ko Long mein badal kar dhoondhein
        return sellerReportRepository.findBySellerId(Long.parseLong(sellerId));
    }

    @Override
    public SellerReport updateSellerReport(SellerReport sellerReport) {
        // Built-in save method hi update ka kaam karta hai
        return sellerReportRepository.save(sellerReport);
    }
}