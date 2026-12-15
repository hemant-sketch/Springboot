package org.example.springdatajpademo.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.CreateUserDto;
import org.example.springdatajpademo.dto.UserDto;
import org.example.springdatajpademo.entities.User;
import org.example.springdatajpademo.exception.UserNotFoundException;
import org.example.springdatajpademo.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Service
@AllArgsConstructor
public class UserService {

    private UserRepository userRepository;

    private UserDto map(User user) {
        return new UserDto(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    private User getLoggedInUser() {
        String email = Objects.requireNonNull(SecurityContextHolder.getContext()
                .getAuthentication())
                .getName();
        
        return userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User not found"));
    }

    public UserDto getCurrentUser() {
        User user = getLoggedInUser();
        return map(user);
    }

    @Transactional
    public UserDto updateCurrentUser(CreateUserDto createUserDto) {
        User user = getLoggedInUser();

        user.setName(createUserDto.getName());
        user.setEmail(createUserDto.getEmail());

        return map(user);
    }

    public List<UserDto> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id : " + id));
        return map(user);
    }

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }

//    public UserDto saveUser(CreateUserDto createUserDto) {
//        User user = new User();
//        user.setEmail(createUserDto.getEmail());
//        user.setName(createUserDto.getName());
//
//        User savedUser = userRepository.save(user);
//        return new UserDto(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
//    }

//    @Transactional
//    public UserDto updateUser(CreateUserDto updateUserDto, Long id) {
//        User user = userRepository.findById(id).orElseThrow();
//        user.setName(updateUserDto.getName());
//        user.setEmail(updateUserDto.getEmail());
//        return new UserDto(user.getId(), user.getName(), user.getEmail());
//    }

//    @Transactional
//    public UserDto patchUser(CreateUserDto patchUserDto, Long id) {
//        User user = userRepository.findById(id).orElseThrow();
//        if(patchUserDto.getName() != null) {
//            user.setName(patchUserDto.getName());
//        }
//        if(patchUserDto.getEmail() != null) {
//            user.setEmail(patchUserDto.getEmail());
//        }
//        return new UserDto(user.getId(), user.getName(), user.getEmail());
//    }


}
