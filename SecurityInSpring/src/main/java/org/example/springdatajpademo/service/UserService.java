package org.example.springdatajpademo.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.CreateUserDto;
import org.example.springdatajpademo.dto.UserDto;
import org.example.springdatajpademo.entities.User;
import org.example.springdatajpademo.exception.UserNotFoundException;
import org.example.springdatajpademo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@AllArgsConstructor
public class UserService {

    private UserRepository userRepository;

    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserDto> userDtoList = new ArrayList<>();

        for(User user : users) {
            UserDto userDto = new UserDto(user.getId(), user.getName(), user.getEmail());
            userDtoList.add(userDto);
        }
        return userDtoList;
    }

    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id : " + id));
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }

    public UserDto saveUser(CreateUserDto createUserDto) {
        User user = new User();
        user.setEmail(createUserDto.getEmail());
        user.setName(createUserDto.getName());

        User savedUser = userRepository.save(user);
        return new UserDto(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
    }

    @Transactional
    public UserDto updateUser(CreateUserDto updateUserDto, Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setName(updateUserDto.getName());
        user.setEmail(updateUserDto.getEmail());
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }

    @Transactional
    public UserDto patchUser(CreateUserDto patchUserDto, Long id) {
        User user = userRepository.findById(id).orElseThrow();
        if(patchUserDto.getName() != null) {
            user.setName(patchUserDto.getName());
        }
        if(patchUserDto.getEmail() != null) {
            user.setEmail(patchUserDto.getEmail());
        }
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
}
