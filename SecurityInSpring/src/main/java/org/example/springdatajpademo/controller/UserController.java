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
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        // return ResponseEntity.status(HttpStatus.OK).body(userService.getUserById(id));
        return ResponseEntity.ok(userService.getUserById(id));
    }

//    @PostMapping
//    public ResponseEntity<UserDto> createUser(@Valid @RequestBody CreateUserDto createUserDto) {
//        return ResponseEntity.status(201).body(userService.saveUser(createUserDto));
//    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@RequestBody CreateUserDto updateUserDto, @PathVariable Long id) {
        return ResponseEntity.status(201).body(userService.updateUser(updateUserDto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserDto> patchUser(@RequestBody CreateUserDto patchUserDto, @PathVariable Long id) {
//        userService.patchUser(patchUserDto, id);
        return ResponseEntity.status(201).body(userService.patchUser(patchUserDto, id));
    }


}
