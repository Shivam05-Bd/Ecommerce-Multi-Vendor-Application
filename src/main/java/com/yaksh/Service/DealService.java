package com.yaksh.Service;

import com.yaksh.model.Deal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DealService {

    List<Deal> getDeals();
    Deal createDeal(Deal deal);
    Deal updateDeal(Deal deal,Long id) throws Exception;

    Deal updateDeal(Deal id) throws Exception;

    void deleteDeal(Deal id) throws Exception;

    void deleteDeal(Long id) throws Exception;
}
