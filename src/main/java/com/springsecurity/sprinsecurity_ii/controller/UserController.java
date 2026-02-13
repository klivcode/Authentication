package com.springsecurity.sprinsecurity_ii.controller;

import com.springsecurity.sprinsecurity_ii.entity.RegisterUserRequest;
import com.springsecurity.sprinsecurity_ii.entity.Role;
import com.springsecurity.sprinsecurity_ii.entity.UserResponse;
import com.springsecurity.sprinsecurity_ii.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    // for pulic users
    @PostMapping("/api/user/register")
    public ResponseEntity<UserResponse> registerUser(@RequestBody RegisterUserRequest registerUserRequest) {
        registerUserRequest.setRole(Role.USER);
        UserResponse userResponse=userService.registerUser(registerUserRequest);
        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/admin/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> registerByAdmin(@RequestBody RegisterUserRequest registerUserRequest){
       UserResponse userResponse=userService.registerUser(registerUserRequest);
        return ResponseEntity.ok(userResponse);
    }
}
