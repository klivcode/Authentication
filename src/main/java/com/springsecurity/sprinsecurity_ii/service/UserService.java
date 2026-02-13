package com.springsecurity.sprinsecurity_ii.service;

import com.springsecurity.sprinsecurity_ii.entity.RegisterUserRequest;
import com.springsecurity.sprinsecurity_ii.entity.UserCredential;
import com.springsecurity.sprinsecurity_ii.entity.UserResponse;
import com.springsecurity.sprinsecurity_ii.repository.UserCredentialRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    private  final UserCredentialRepo  userCredentialRepo;
    private  final PasswordEncoder passwordEncoder;

    public UserService(UserCredentialRepo userCredentialRepo, PasswordEncoder passwordEncoder) {
        this.userCredentialRepo = userCredentialRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(RegisterUserRequest  registerUserRequest){
        // TODO check if the user already present
        if(userCredentialRepo.findByUsername(registerUserRequest.getUsername().toLowerCase()).isPresent()){
            throw  new RuntimeException("Username already exists");
        }

        //TODO encode the password in request
        UserCredential userCredential = new UserCredential();
        userCredential.setUsername(registerUserRequest.getUsername().toLowerCase());
        userCredential.setRole(registerUserRequest.getRole());
        userCredential.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));

        // Save the user
        UserCredential savedUser= userCredentialRepo.save(userCredential);
        return new UserResponse(savedUser.getId(),savedUser.getUsername(),savedUser.getRole().name());

    }
}
