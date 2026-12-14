package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.dto.AuthResponse;
import com.cfs.BookMyShow.dto.LoginRequest;
import com.cfs.BookMyShow.dto.UserRequest;
import com.cfs.BookMyShow.entity.User;
import com.cfs.BookMyShow.enums.Role;
import com.cfs.BookMyShow.repository.UserRepository;
import com.cfs.BookMyShow.security.JwtUtil;
import com.cfs.BookMyShow.exception.ResourceNotFoundException;
import com.cfs.BookMyShow.exception.DuplicateResourceException;
import com.cfs.BookMyShow.exception.InvalidCredentialsException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;


    public User register(UserRequest request ){ 
        if(userRepository.existsByEmail(request.getEmail())){
                
                throw new DuplicateResourceException(" user already Exists by email"+request.getEmail()); 
        }


            User user = User.builder()
                    .name(request.getName())
                    .email(request.getEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .phone(request.getPhone())
                    .role(Role.USER)
                    .build();
    return userRepository.save(user);
    }

    public AuthResponse Login(LoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new InvalidCredentialsException("Invalid email or password")); 

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
        
            throw new InvalidCredentialsException("Invalid email or password"); 
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .type("Bearer")
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }

    
    public User registerAdmin(UserRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            
            throw new DuplicateResourceException(" user already Exists by email"+request.getEmail()); 
        }
        User admin = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(Role.ADMIN)   
                .build();
        return userRepository.save(admin);
    }

    public User getUserByEmail(String email){
        
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("user not found by email "+email)); 
    }

    public List<User> getAllUser(){
        return userRepository.findAll();

    }
    public  User getUserById(Long id){
     
     return userRepository.findById(id)
             .orElseThrow(() -> new ResourceNotFoundException("user not found by id"+id)); 
    }

 }
