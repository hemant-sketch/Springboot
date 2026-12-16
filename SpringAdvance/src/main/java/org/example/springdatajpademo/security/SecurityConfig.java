package org.example.springdatajpademo.security;

import io.jsonwebtoken.Jwt;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@RequiredArgsConstructor
@Configuration    //yeh btagea ki ismpe bean method define krenege
public class SecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;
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

                                // PRODUCTS - specific paths before wildcards
                                .requestMatchers(HttpMethod.GET, "/api/v1/products/admin").hasRole("ADMIN")

                                .requestMatchers(HttpMethod.GET, "/api/v1/products", "/api/v1/products/")
                                .hasAnyRole("USER", "ADMIN")

                                .requestMatchers(HttpMethod.GET, "/api/v1/products/*")
                                .hasAnyRole("USER", "ADMIN")

                                .requestMatchers(HttpMethod.POST, "/api/v1/products")
                                .hasRole("ADMIN")

                                .requestMatchers(HttpMethod.PUT, "/api/v1/products/*")
                                .hasRole("ADMIN")

                                .requestMatchers(HttpMethod.DELETE, "/api/v1/products/*")
                                .hasRole("ADMIN")

                                // User
                                .requestMatchers("/api/v1/users/me").hasRole("USER")

                                // Admin
                                .requestMatchers("/api/v1/users/**").hasRole("ADMIN")

                                // Order User
                                .requestMatchers(HttpMethod.POST, "/api/v1/orders").hasRole("USER")
                                .requestMatchers("/api/v1/orders/my/**").hasRole("USER")

                                // Orders Admin
                                .requestMatchers(HttpMethod.GET, "/api/v1/orders").hasRole("ADMIN")
                                .requestMatchers("/api/v1/orders/user/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE , "/api/v1/orders/**").hasRole("ADMIN")

                                .anyRequest()
                                .authenticated())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);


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

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) {
        return authConfig.getAuthenticationManager();
    }
}
