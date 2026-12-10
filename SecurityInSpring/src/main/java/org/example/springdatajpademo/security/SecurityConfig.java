package org.example.springdatajpademo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration    //yeh btagea ki ismpe bean method define krenege
public class SecurityConfig {
//    @Bean
//    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
//        httpSecurity
//                .csrf(csrf -> csrf.disable())
//                .authorizeHttpRequests(auth ->
//                        auth.requestMatchers(HttpMethod.POST, "/api/users")
//                                .permitAll()
//                                .requestMatchers("/api/users/**")
//                                .hasRole("ADMIN")
//                                .requestMatchers("/api/users/*/orders/**")
//                                .hasAnyRole("ADMIN", "USER")
//                                .anyRequest()
//                                .authenticated()
//                )
//                .httpBasic(Customizer.withDefaults());
//        return httpSecurity.build();
//    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
        httpSecurity
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/api/v1/auth/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
                                .requestMatchers("/api/users/*/orders/**").hasAnyRole("ADMIN", "USER")
                                .requestMatchers("/api/users/**").hasRole("ADMIN")
                                .anyRequest()
                                .authenticated());

        return httpSecurity.build();
    }

//    @Bean
//    UserDetailsManager userDetailsManager(PasswordEncoder passwordEncoder) {
//        UserDetails admin = User.withUsername("Admin")
//                .roles("ADMIN")
//                .password(passwordEncoder.encode("pass123"))
//                .build();
//
//        UserDetails user = User.withUsername("Hemant")
//                .roles("USER")
//                .password(passwordEncoder.encode("user123"))
//                .build();
//
//        return new InMemoryUserDetailsManager(user, admin);
//    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
