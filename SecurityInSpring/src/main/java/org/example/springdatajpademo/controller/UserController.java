package org.example.springdatajpademo.controller;


import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.CreateUserDto;
import org.example.springdatajpademo.dto.UserDto;
import org.example.springdatajpademo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    // User -> own profile
    @GetMapping("/me")
    public ResponseEntity<UserDto> getMe() { return ResponseEntity.ok(userService.getCurrentUser());}

    @PutMapping("/me")
    public ResponseEntity<UserDto> updateMe(@RequestBody CreateUserDto createUserDto) {
        return ResponseEntity.ok(userService.updateCurrentUser(createUserDto));
    }


    // Admin -> all users
    @GetMapping
    public List<UserDto> getUsers() {
        return userService.getUsers();
    }

    // Admin -> specific user
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // Admin -> delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }


//    @PutMapping("/{id}")
//    public ResponseEntity<UserDto> updateUser(@RequestBody CreateUserDto updateUserDto, @PathVariable Long id) {
//        return ResponseEntity.status(201).body(userService.updateUser(updateUserDto, id));
//    }
//
//
//
//    @PatchMapping("/{id}")
//    public ResponseEntity<UserDto> patchUser(@RequestBody CreateUserDto patchUserDto, @PathVariable Long id) {
////        userService.patchUser(patchUserDto, id);
//        return ResponseEntity.status(201).body(userService.patchUser(patchUserDto, id));
//    }


}
