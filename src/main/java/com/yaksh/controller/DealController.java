package com.yaksh.controller;


import com.yaksh.Service.DealService;
import com.yaksh.model.Deal;
import com.yaksh.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/deals")
public class DealController {
    private  final DealService dealService;

    @PatchMapping
    public ResponseEntity<Deal> createDeals(
            @RequestBody Deal deals){
        Deal createdDeals = dealService.createDeal(deals);

        return new ResponseEntity<>(createdDeals, HttpStatus.ACCEPTED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Deal> updateDeals(
            @PathVariable Long id,
            @RequestBody Deal deal) throws Exception{
        Deal updatedDeals = dealService.updateDeal(deal,id);

        return ResponseEntity.ok(updatedDeals);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteDeals(
            @PathVariable Deal id) throws Exception{
        dealService.deleteDeal(id);

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Deal deleted");

        return new ResponseEntity<>(apiResponse, HttpStatus.ACCEPTED);
    }
}
