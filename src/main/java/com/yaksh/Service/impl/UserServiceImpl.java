package com.yaksh.Service.impl;

import com.yaksh.AppConfig.JwtProvider;
import com.yaksh.Service.UserService;
import com.yaksh.model.Cart;
import com.yaksh.model.User;
import com.yaksh.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.header.writers.StaticHeadersWriter;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;
    @Override
    public User findUserByJwt(String jwt) throws Exception {
        String email=jwtProvider.getEmailFromJwtToken(jwt);

        User user = this.findUserByEmail(email);

//        if(user==null){
//            throw new Exception("user not found with email -"+email);
//        }
        return this.findUserByEmail(email);
    }

    @Override
    public User findUserByEmail(String email) throws Exception {
        User user = userRepository.findByEmail(email);
        if(user==null){
            throw new Exception("user not found with email - "+email);
        }
        return user;
    }

    @Override
    public User findUserByJwtToken(String jwt) throws Exception{
        String email = jwtProvider.getEmailFromJwtToken(jwt); // Check karo prefix "seller_" toh nahi aa raha?
        User user = userRepository.findByEmail(email);
        if(user == null) {
            throw new Exception("User not found with email: " + email);
        }
        return user;
    }

    @Override
    public Cart findUserCart(User user) {
        return null;
    }
}
