package com.yaksh.Service.impl;

import com.yaksh.domain.USER_ROLE;
import com.yaksh.model.Seller;
import com.yaksh.model.User;
import com.yaksh.repository.UserRepository;
import com.yaksh.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CustomUserServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SellerRepository sellerRepository;
    //private final UserRepository userRepository;
    //private final SellerRepository sellerRepository;
    private static final String SELLER_PREFIX = "seller_";

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 1. Pehle Seller table mein check karein
        Seller seller = sellerRepository.findByEmail(username);
        if (seller != null) {
            String role = (seller.getRole() != null) ? seller.getRole().toString() : "ROLE_SELLER";
            return new org.springframework.security.core.userdetails.User(
                    seller.getEmail(),
                    seller.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority(role))
            );
        }

        // 2. Agar seller nahi mila, tab normal User table mein check karein
        User user = userRepository.findByEmail(username);
        if (user != null) {
            return new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority(user.getRole().toString()))
            );
        }

        throw new UsernameNotFoundException("User or Seller not found with email: " + username);
    }

    private UserDetails buildUserDetails(String email, String password, USER_ROLE role) {
        if (role == null) role = USER_ROLE.ROLE_CUSTOMER;
        List<GrantedAuthority> authorityList = new ArrayList<>();
        authorityList.add(new SimpleGrantedAuthority(role.name()));

        return new org.springframework.security.core.userdetails.User(email, password, authorityList);
    }
}