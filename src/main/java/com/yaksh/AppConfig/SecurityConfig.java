////package com.yaksh.AppConfig;
////
//////package com.yaksh.config;
////
////import org.springframework.context.annotation.Bean;
////import org.springframework.context.annotation.Configuration;
////import org.springframework.security.config.annotation.web.builders.HttpSecurity;
////import org.springframework.security.config.http.SessionCreationPolicy;
////import org.springframework.security.web.SecurityFilterChain;
////import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
////import com.yaksh.config.JwtTokenValidator; // Aapka JWT Filter
////
////@Configuration
////public class SecurityConfig {
////    @Bean
////    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
////
////        http.sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
////                .authorizeHttpRequests(Authorize -> Authorize
////                        .requestMatchers("/api/sellers/**").authenticated() // Sellers ke liye login zaroori
////                        .requestMatchers("/api/products/**").permitAll()    // Products sab dekh sakte hain
////                        .anyRequest().permitAll() // Baaki sab temporary allow kar rahe hain
////                )
////                .addFilterBefore(new JwtTokenValidator(), BasicAuthenticationFilter.class) // JWT Filter yahan lagao
////                .csrf(csrf -> csrf.disable()) // Sabse important: Isse 403 hat jayega
////                .cors(cors -> cors.disable());
////
////        return http.build();
////    }
////}
//
////
////package com.yaksh.AppConfig;
////
////import jakarta.servlet.http.HttpServletRequest;
////import org.springframework.context.annotation.Bean;
////import org.springframework.context.annotation.Configuration;
////import org.springframework.security.config.annotation.web.builders.HttpSecurity;
////import org.springframework.security.config.http.SessionCreationPolicy;
////import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
////import org.springframework.security.crypto.password.PasswordEncoder;
////import org.springframework.security.web.SecurityFilterChain;
////import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
////import org.springframework.web.cors.CorsConfiguration;
////import org.springframework.web.cors.CorsConfigurationSource;
////
////import java.util.Collections;
////
////@Configuration
////public class SecurityConfig {
////
////    @Bean
////    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
////        http.sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
////                .authorizeHttpRequests(Authorize -> Authorize
////                        .requestMatchers("/api/sellers/**").hasAnyRole("SELLER", "ADMIN")
////                        .requestMatchers("/api/**").authenticated()
////                        .anyRequest().permitAll()
////                )
////                .addFilterBefore(new JwtTokenValidator(), BasicAuthenticationFilter.class)
////                .csrf(csrf -> csrf.disable()) // Isse 403 error solve hoga
////                .cors(cors -> cors.configurationSource(corsConfigurationSource()));
////
////        return http.build();
////    }
////
////    private CorsConfigurationSource corsConfigurationSource() {
////        return new CorsConfigurationSource() {
////            @Override
////            public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
////                CorsConfiguration cfg = new CorsConfiguration();
////                cfg.setAllowedOrigins(Collections.singletonList("*"));
////                cfg.setAllowedMethods(Collections.singletonList("*"));
////                cfg.setAllowedHeaders(Collections.singletonList("*"));
////                cfg.setExposedHeaders(Collections.singletonList("Authorization"));
////                cfg.setMaxAge(3600L);
////                return cfg;
////            }
////        };
////    }
////
////    @Bean
////    public PasswordEncoder passwordEncoder() {
////        return new BCryptPasswordEncoder();
////    }
////}
//
//
//package com.yaksh.AppConfig;
//
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.CorsConfigurationSource;
//
//import java.util.Collections;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                .authorizeHttpRequests(Authorize -> Authorize
//                        .requestMatchers("/api/sellers/**").hasAnyRole("SELLER", "ADMIN")
//                        .requestMatchers("/api/**").authenticated()
//                        .anyRequest().permitAll()
//                )
//                .addFilterBefore(new JwtTokenValidator(), BasicAuthenticationFilter.class)
//                .csrf(csrf -> csrf.disable()) // Isse 403 error nahi aayega Postman mein
//                .cors(cors -> cors.configurationSource(corsConfigurationSource()));
//
//        return http.build();
//    }
//
//    private CorsConfigurationSource corsConfigurationSource() {
//        return new CorsConfigurationSource() {
//            @Override
//            public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
//                CorsConfiguration cfg = new CorsConfiguration();
//                cfg.setAllowedOrigins(Collections.singletonList("*"));
//                cfg.setAllowedMethods(Collections.singletonList("*"));
//                cfg.setAllowedHeaders(Collections.singletonList("*"));
//                cfg.setExposedHeaders(Collections.singletonList("Authorization"));
//                cfg.setMaxAge(3600L);
//                return cfg;
//            }
//        };
//    }
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//}