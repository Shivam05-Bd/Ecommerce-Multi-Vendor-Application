//package com.yaksh.AppConfig;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.*;
//
//@Component
//public class JwtProvider {
//
//    // StandardCharsets use karna best practice hai
//    private final SecretKey key = Keys.hmacShaKeyFor(JWT_CONSTANT.SECRET_KEY.getBytes(StandardCharsets.UTF_8));
//
//    public String generateToken(Authentication auth) {
//        Collection<? extends GrantedAuthority> authorities = auth.getAuthorities();
//        String roles = populateAuthorities(authorities);
//        //System.out.println("Generating Token for Authorities: " + roles);
//
//        return Jwts.builder()
//                .issuedAt(new Date())
//                .expiration(new Date(new Date().getTime() + 86400000)) // 24 Hours
//                .claim("email", auth.getName())
//                .claim("authorities", roles)
//                .signWith(key) // Agar error aaye toh signWith(key, Jwts.SIG.HS256) use karein
//                .compact();
//    }
//
//    public String getEmailFromJwtToken(String jwt) {
//        if (jwt != null && jwt.startsWith("Bearer ")) {
//            jwt = jwt.substring(7);
//        }
//
//        try {
//            Claims claims = Jwts.parser()
//                    .verifyWith(key)
//                    .build()
//                    .parseSignedClaims(jwt)
//                    .getPayload();
//
//            return String.valueOf(claims.get("email"));
//        } catch (Exception e) {
//            System.out.println("Invalid JWT Token: " + e.getMessage());
//            return null;
//        }
//    }
//
//
//    private String populateAuthorities(Collection<? extends GrantedAuthority> authorities) {
//        Set<String> auths = new HashSet<>();
//        for (GrantedAuthority authority : authorities) {
//            auths.add(authority.getAuthority());
//        }
//        return String.join(",", auths);
//    }
//}


//package com.yaksh.AppConfig;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Component
//public class JwtProvider {
//
//    private final SecretKey key = Keys.hmacShaKeyFor(JWT_CONSTANT.SECRET_KEY.getBytes(StandardCharsets.UTF_8));
//
//    public String generateToken(Authentication auth) {
//        // Authorities ko clean string mein convert karna (e.g., "SELLER,ADMIN")
//        String roles = auth.getAuthorities().stream()
//                .map(GrantedAuthority::getAuthority)
//                .collect(Collectors.joining(","));
//
//        return Jwts.builder()
//                .issuedAt(new Date())
//                .expiration(new Date(new Date().getTime() + 86400000)) // 24 Hours
//                .claim("email", auth.getName())
//                .claim("authorities", roles)
//                .signWith(key)
//                .compact();
//    }
//
//    public String getEmailFromJwtToken(String jwt) {
//        if (jwt != null && jwt.startsWith("Bearer ")) jwt = jwt.substring(7);
//        try {
//            Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(jwt).getPayload();
//            return String.valueOf(claims.get("email"));
//        } catch (Exception e) {
//            return null;
//        }
//    }
//}


package com.yaksh.AppConfig;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class JwtProvider {

    private final SecretKey key = Keys.hmacShaKeyFor(JWT_CONSTANT.SECRET_KEY.getBytes(StandardCharsets.UTF_8));

    public String generateToken(Authentication auth) {
        // Step 1: Authorities ko extract karke string banao (e.g., "ROLE_SELLER")
        String roles = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));

        // Step 2: Token build karo
        return Jwts.builder()
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime() + 86400000)) // 24 Hours
                .claim("email", auth.getName())
                .claim("authorities", roles) // Yeh key Validator se match honi chahiye
                .signWith(key)
                .compact();
    }

    public String getEmailFromJwtToken(String jwt) {
        if (jwt != null && jwt.startsWith("Bearer ")) jwt = jwt.substring(7);
        try {
            Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(jwt).getPayload();
            return String.valueOf(claims.get("email"));
        } catch (Exception e) {
            return null;
        }
    }
}