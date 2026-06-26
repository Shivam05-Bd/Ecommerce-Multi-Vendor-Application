package com.yaksh.controller;


import com.yaksh.Service.CartService;
import com.yaksh.Service.CouponService;
import com.yaksh.Service.UserService;
import com.yaksh.model.Cart;
import com.yaksh.model.Coupon;
import com.yaksh.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/coupons")
public class AdminCouponController {
    private final CouponService couponService;
    private final UserService userService;
    private final CartService cartService;

    @PatchMapping("/apply")
    public ResponseEntity<Cart> applyCoupon(
            @RequestParam String apply,
            @RequestParam String code,
            @RequestParam double orderValue,
            @RequestHeader("Authorization") String jwt)
        throws Exception{
        User user=userService.findUserByJwtToken(jwt);
        Cart cart;
        if(apply.equals("true")){
            cart=couponService.applyCoupon(code,orderValue,user);
        }
        else {
            cart= couponService.removeCoupon(code,user);
        }
        return ResponseEntity.ok(cart);
    }

    @PatchMapping("/admin/create")
    public ResponseEntity<Coupon> createCoupon(
            @RequestBody Coupon coupon){
        Coupon createdCoupon = couponService.createCoupon(coupon);
        return ResponseEntity.ok(createdCoupon);
    }

    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<?> deleteCoupon(
            @PathVariable Long id) throws Exception{
        couponService.deleteCoupon(id);
        return ResponseEntity.ok("coupon deleted successfully");
    }

    @GetMapping("/admin/add")
    public ResponseEntity<List<Coupon>> getAllCoupons(){
        List<Coupon> coupons = couponService.findCoupon();
        return ResponseEntity.ok(coupons);
    }
}
