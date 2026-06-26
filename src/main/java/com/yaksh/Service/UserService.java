package com.yaksh.Service;

import com.yaksh.model.Cart;
import com.yaksh.model.User;

public interface UserService {


    User findUserByJwt(String jwt) throws Exception;
    User findUserByEmail(String email) throws Exception;

    User findUserByJwtToken(String jwt) throws Exception;

    Cart findUserCart(User user);
}
