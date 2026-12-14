package org.example.springdatajpademo.controller;

import lombok.RequiredArgsConstructor;
import org.example.springdatajpademo.dto.CreateUserDto;
import org.example.springdatajpademo.dto.LoginDto;
import org.example.springdatajpademo.dto.LoginResponseDto;
import org.example.springdatajpademo.dto.RegisterUserDto;
import org.example.springdatajpademo.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterUserDto> registerUser(@RequestBody CreateUserDto createUserDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(createUserDto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(@RequestBody LoginDto loginDto) {
        return ResponseEntity.status(HttpStatus.OK).body(authService.loginUser(loginDto));
    }

//    @Post
 }
