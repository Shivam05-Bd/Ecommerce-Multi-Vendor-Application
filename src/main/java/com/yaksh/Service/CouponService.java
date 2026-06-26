package com.yaksh.Service;

import com.yaksh.model.Cart;
import com.yaksh.model.Coupon;
import com.yaksh.model.User;

import java.util.List;

public interface CouponService {

    Cart applyCoupon(String code, double orderValue, User user) throws Exception;
    Cart removeCoupon(String code, User user) throws Exception;
    Coupon findCouponById(Long id) throws Exception;
    Coupon createCoupon(Coupon coupon);
    List<Coupon> findCoupon();
    void deleteCoupon(Long id) throws Exception;
}
