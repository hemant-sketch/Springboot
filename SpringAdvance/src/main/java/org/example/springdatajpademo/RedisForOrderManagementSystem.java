package org.example.springdatajpademo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching  // will activate cache system
public class RedisForOrderManagementSystem {

//    @Bean
//    CommandLineRunner generatePasswordHash(PasswordEncoder encoder) {
//        return args -> {
//            System.out.println("BCrypt Hash: " + encoder.encode("pass123"));
//        };
//    }

    public static void main(String[] args) {
        SpringApplication.run(RedisForOrderManagementSystem.class, args);
    }

}
