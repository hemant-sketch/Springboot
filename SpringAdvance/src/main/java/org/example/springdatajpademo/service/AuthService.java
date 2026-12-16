package org.example.springdatajpademo.service;

import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.CreateUserDto;
import org.example.springdatajpademo.dto.LoginDto;
import org.example.springdatajpademo.dto.LoginResponseDto;
import org.example.springdatajpademo.dto.RegisterUserDto;
import org.example.springdatajpademo.entities.Role;
import org.example.springdatajpademo.entities.User;
import org.example.springdatajpademo.repository.UserRepository;
import org.example.springdatajpademo.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@AllArgsConstructor
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public RegisterUserDto registerUser(CreateUserDto createUserDto) {
        User user = new User();
        user.setEmail(createUserDto.getEmail());
        user.setName(createUserDto.getName());
        user.setPassword(passwordEncoder.encode(createUserDto.getPassword()));
        user.setRole(Role.USER);

        User savedUser = userRepository.save(user);
        return new RegisterUserDto(savedUser.getName(), savedUser.getId());
    }

    public LoginResponseDto loginUser(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
        );

        String jwtToken = jwtService.generateJwtToken((UserDetails) Objects.requireNonNull(authentication.getPrincipal()));
        return new LoginResponseDto(jwtToken);
    }
}
