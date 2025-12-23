package com.deep.controller;

import com.deep.entity.UserDetails;
import com.deep.service.serviceImpl.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user/")
public class UserController {

    @Autowired
    private UserServiceImpl userService;

    @PostMapping
    public ResponseEntity<UserDetails> createUser(@RequestBody UserDetails userDetails){
        UserDetails savedUser = userService.createUser(userDetails);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserDetails>> getAllUserDetails(){
        UserDetails users = (UserDetails) userService.getAllUsers();
        return ResponseEntity.ok((List<UserDetails>) users);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDetails> getUserDetailsByUserId(@PathVariable Long userId) {
        UserDetails user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDetails> updateUser(@PathVariable Long userId, @Valid UserDetails userDetails){
        UserDetails updated = userService.updateUser(userId, userDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteuserDetails(@PathVariable Long userId){
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}
