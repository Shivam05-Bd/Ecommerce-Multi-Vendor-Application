package com.yaksh.Service;

import com.yaksh.model.Seller;
import com.yaksh.model.SellerReport;

public interface SellerReportService {
    SellerReport getSellerReport(String sellerId);
    SellerReport updateSellerReport(SellerReport sellerReport);

    SellerReport getSellerReport(Seller seller);
}
