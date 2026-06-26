//package com.yaksh.Service.impl;
//
//import com.yaksh.Service.DealService;
//import com.yaksh.model.Deal;
//import com.yaksh.model.HomeCategory;
//import com.yaksh.repository.DealRepository;
//import com.yaksh.repository.HomeCategoryRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//@Service
//@RequiredArgsConstructor
//
//public class DealServiceImpl implements DealService {
//
//    private final DealRepository dealRepository;
//    private final HomeCategoryRepository homeCategoryRepository;
//
//    @Override
//    public List<Deal> getDeals() {
//        return dealRepository.findAll();
//
//    }
//
//    @Override
//    public Deal createDeal(Deal deal) {
//        HomeCategory category = homeCategoryRepository.findById(deal.getCategory().getId()).orElse(null);
//        Deal newDeal = dealRepository.save(deal);
//        newDeal.setCategory(category);
//        newDeal.setDiscount(deal.getDiscount());
//        return dealRepository.save(newDeal);
//    }
//
//    @Override
//    public Deal updateDeal(Deal deal, Long id) throws Exception {
//        Deal existingDeal = dealRepository.findById(id).orElse(null);
//        HomeCategory category = homeCategoryRepository.findById(deal.getCategory().getId()).orElse(null);
//
//        if (existingDeal != null) {
//            if (deal.getDiscount() != null) {
//                existingDeal.setDiscount(deal.getDiscount());
//            }
//            if (category != null) {
//                existingDeal.setCategory(category);
//            }
//            return dealRepository.save(existingDeal);
//        }
//        throw new Exception("Deal not Found");
//    }
//
//    @Override
//    public Deal updateDeal(Deal id) throws Exception {
//        return null;
//    }
//
//    @Override
//    public void deleteDeal(Deal id) throws Exception {
//
//        Deal deal = (Deal) dealRepository.findById(id).orElseThrow(() ->
//                new Exception("deal not found"));
//        dealRepository.delete(deal);
//    }
//}



package com.yaksh.Service.impl;

import com.yaksh.Service.DealService;
import com.yaksh.model.Deal;
import com.yaksh.model.HomeCategory;
import com.yaksh.repository.DealRepository;
import com.yaksh.repository.HomeCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DealServiceImpl implements DealService {

    private final DealRepository dealRepository;
    private final HomeCategoryRepository homeCategoryRepository;

    @Override
    public List<Deal> getDeals() {
        return dealRepository.findAll();
    }

    @Override
    public Deal createDeal(Deal deal) {
        // Category check karein
        if (deal.getCategory() != null) {
            HomeCategory category = homeCategoryRepository.findById(deal.getCategory().getId()).orElse(null);
            deal.setCategory(category);
        }
        return dealRepository.save(deal);
    }

    @Override
    public Deal updateDeal(Deal deal, Long id) throws Exception {
        Deal existingDeal = dealRepository.findById(id).orElseThrow(() ->
                new Exception("Deal not found with id: " + id));

        if (deal.getDiscount() != null) {
            existingDeal.setDiscount(deal.getDiscount());
        }

        if (deal.getCategory() != null) {
            HomeCategory category = homeCategoryRepository.findById(deal.getCategory().getId()).orElse(null);
            existingDeal.setCategory(category);
        }

        return dealRepository.save(existingDeal);
    }

    // Is method ki shayad zaroorat nahi hai agar ID upar wale mein pass ho rahi hai
    @Override
    public Deal updateDeal(Deal deal) throws Exception {
        return dealRepository.save(deal);
    }

    @Override
    public void deleteDeal(Deal id) throws Exception {

    }

    @Override
    public void deleteDeal(Long id) throws Exception { // FIXED: Param type Long hona chahiye
        Deal deal = dealRepository.findById(id).orElseThrow(() ->
                new Exception("Deal not found with id: " + id));

        dealRepository.delete(deal);
    }
}