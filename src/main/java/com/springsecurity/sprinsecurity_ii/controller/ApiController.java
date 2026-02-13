package com.springsecurity.sprinsecurity_ii.controller;


import com.springsecurity.sprinsecurity_ii.entity.UserCredential;
import com.springsecurity.sprinsecurity_ii.repository.UserCredentialRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping
public class ApiController {
    @Autowired
    UserCredentialRepo userCredentialRepo;
    @GetMapping("/user")
    public Optional<UserCredential> getUser(String username)
    {
        return userCredentialRepo.findByUsername(username);
    }



    @GetMapping("/admin/dash")
    @PreAuthorize("hasAuthority('READ')") // hasAnyRole('ADMIN','USER')

    public String checkAdmin()
    {
        return "Admin Dashboard";
    }

    @GetMapping("/user/dash")
    @PreAuthorize("hasAuthority('READ')")
//    @PreAuthorize("hasAnyRole('ADMIN','USER')") // for any role
    public String checkUser(){
        return "User Dashboard";
    }



}
