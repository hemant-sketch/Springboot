package org.example.springdatajpademo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SpringDataJpaDemoApplication {

//    @Bean
//    CommandLineRunner generatePasswordHash(PasswordEncoder encoder) {
//        return args -> {
//            System.out.println("BCrypt Hash: " + encoder.encode("pass123"));
//        };
//    }

    public static void main(String[] args) {
        SpringApplication.run(SpringDataJpaDemoApplication.class, args);
    }

}
