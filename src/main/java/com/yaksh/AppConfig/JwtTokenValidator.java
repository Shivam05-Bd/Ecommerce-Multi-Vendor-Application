package com.yaksh.AppConfig;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class JwtTokenValidator extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String jwt = request.getHeader("Authorization");

        if (jwt != null && jwt.startsWith("Bearer ")) {
            jwt = jwt.substring(7);
            try {
                SecretKey key = Keys.hmacShaKeyFor(JWT_CONSTANT.SECRET_KEY.getBytes(StandardCharsets.UTF_8));

                Claims claims = Jwts.parser()
                        .verifyWith(key)
                        .build()
                        .parseSignedClaims(jwt)
                        .getPayload();

                String email = String.valueOf(claims.get("email"));

                // Authorities nikalne ka sabse safe tarika
                Object authoritiesObj = claims.get("authorities");
                String authorities = String.valueOf(authoritiesObj);

                if (authorities != null && !authorities.equalsIgnoreCase("null") && !authorities.isEmpty()) {
                    // Formatting: Brackets aur spaces hatayein
                    authorities = authorities.replace("[", "").replace("]", "").trim();

                    List<GrantedAuthority> auths = AuthorityUtils.commaSeparatedStringToAuthorityList(authorities);

                    // DEBUG LOGS (Inhe IntelliJ console mein check karein)
                    System.out.println("VALIDATOR -> Raw Authorities from JWT: " + authorities);
                    System.out.println("VALIDATOR -> Final GrantedAuthorities: " + auths);

                    Authentication authentication = new UsernamePasswordAuthenticationToken(email, null, auths);
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (Exception e) {
                // SecurityContext clear karna zaroori hai agar token invalid ho
                SecurityContextHolder.clearContext();
                System.out.println("JWT VALIDATION FAILED: " + e.getMessage());
            }
        }
        filterChain.doFilter(request, response);
    }

//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String jwt = request.getHeader("Authorization");
//
//        if (jwt != null && jwt.startsWith("Bearer ")) {
//            jwt = jwt.substring(7);
//            try {
//                SecretKey key = Keys.hmacShaKeyFor(JWT_CONSTANT.SECRET_KEY.getBytes(StandardCharsets.UTF_8));
//
//                Claims claims = Jwts.parser()
//                        .verifyWith(key)
//                        .build()
//                        .parseSignedClaims(jwt)
//                        .getPayload();
//
//                String email = String.valueOf(claims.get("email"));
//                Object authoritiesObj = claims.get("authorities");
//
//                if (authoritiesObj != null) {
//                    String authStr = String.valueOf(authoritiesObj)
//                            .replace("[", "").replace("]", "")
//                            .replace(" ", "").replace("\"", "");
//
//                    if (!authStr.isEmpty() && !authStr.equals("null")) {
//                        List<GrantedAuthority> auths = AuthorityUtils.commaSeparatedStringToAuthorityList(authStr);
//
//                        // Console check ke liye
//                        System.out.println("VALIDATOR -> Found Authorities: " + auths);
//
//                        Authentication authentication = new UsernamePasswordAuthenticationToken(email, null, auths);
//                        SecurityContextHolder.getContext().setAuthentication(authentication);
//                    }
//                }
//            } catch (Exception e) {
//                SecurityContextHolder.clearContext();
//                System.out.println("JWT ERROR: " + e.getMessage());
//            }
//        }
//        filterChain.doFilter(request, response);
//    }
}