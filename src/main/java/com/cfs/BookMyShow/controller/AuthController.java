package com.cfs.BookMyShow.controller;

import jakarta.validation.Valid;
import com.cfs.BookMyShow.dto.AuthResponse;
import com.cfs.BookMyShow.dto.LoginRequest;
import com.cfs.BookMyShow.dto.UserRequest;
import com.cfs.BookMyShow.entity.User;
import com.cfs.BookMyShow.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


  
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody UserRequest request){
       
        return ResponseEntity.ok(userService.register(request));
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(userService.Login(loginRequest));
    }


    @GetMapping("/me")
    public ResponseEntity<User> getMyProfile(Authentication authentication){
        if(authentication == null || !authentication.isAuthenticated()){
            throw new RuntimeException("You must be logged in to view your profile");
        }
        return ResponseEntity.ok(userService.getUserByEmail(authentication.getName()));
    }
}
