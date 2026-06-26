package com.yaksh.Service.impl;

import com.yaksh.Service.CouponService;
import com.yaksh.model.Cart;
import com.yaksh.model.Coupon;
import com.yaksh.model.User;
import com.yaksh.repository.CartRepository;
import com.yaksh.repository.CouponRepository;
import com.yaksh.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.sql.internal.ParameterRecognizerImpl;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
@RequiredArgsConstructor


public class CouponServiceImpl implements CouponService {
    private final CouponRepository couponRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    @Override
    public Cart applyCoupon(String code, double orderValue, User user) throws Exception {
        Coupon coupon = cartRepository.findByUserId(user.getId());
        Cart cart = cartRepository.findByUserId(user.getId());

        if(coupon==null){
            throw new Exception("coupon not valid");
        }
        if(user.getUsedCoupons().contains(coupon)){
            throw new Exception("coupon already used");
        }
        if(orderValue<coupon.getMinimumOrderValue()){
            throw new Exception("valid for minimum order value "+coupon.getMinimumOrderValue());
        }
        if(coupon.isActive() && LocalDate.now().isAfter(coupon.getValidityStartDate())
        ){
            user.getUsedCoupons().add(coupon);
            userRepository.save(user);

            double discountPrice = ( cart.getTotalSellingPrice()*coupon.getDiscountPercentage()/100);

            cart.setTotalSellingPrice( cart.getTotalSellingPrice()-discountPrice);
            cart.setCouponCode(code);
            cartRepository.save(cart);
        }
        throw new Exception("coupon not valid");
    }

    @Override
    public Cart removeCoupon(String code, User user) throws Exception {
        Coupon coupon = couponRepository.findByCode(code);

        if(coupon==null){
            throw new Exception("coupon not found...");
        }
        Cart cart = cartRepository.findByUserId(user.getId());
        double discountPrice = ( cart.getTotalSellingPrice()* coupon.getDiscountPercentage()/100);

        cart.setTotalSellingPrice(cart.getTotalSellingPrice()-discountPrice);
        cart.setCouponCode(null);

        return cartRepository.save(cart);

    }

    @Override
    public Coupon findCouponById(Long id) throws Exception{
        return couponRepository.findById(id).orElseThrow(()->
        new Exception("coupon not found"));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Coupon createCoupon(Coupon coupon) {
        return couponRepository.save(coupon);
    }

    @Override
    public List<Coupon> findCoupon() {
        return couponRepository.findAll();
    }

    @Override
    public void deleteCoupon(Long id) throws Exception{
        findCouponById(id);
        couponRepository.deleteById(id);

    }
}