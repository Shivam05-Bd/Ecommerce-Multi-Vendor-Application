//package com.yaksh.repository;
//
//import com.yaksh.model.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface UserRepository extends JpaRepository<User, Long> {
//
//
//    static User findEmail(String email) {
//        return null;
//    }
//}


package com.yaksh.repository;

import com.yaksh.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring is naam ko dekh kar apne aap query bana lega:
    // SELECT * FROM users WHERE email = ?
    User findByEmail(String email);

}