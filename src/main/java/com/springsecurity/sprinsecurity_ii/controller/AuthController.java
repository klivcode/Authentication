package com.springsecurity.sprinsecurity_ii.controller;


import com.springsecurity.sprinsecurity_ii.entity.AuthRequest;
import com.springsecurity.sprinsecurity_ii.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtils  jwtUtils;

    @PostMapping("/login")
    public String generateToken(@RequestBody AuthRequest authRequest){

        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );

            // TODO create jwt token
            return jwtUtils.generateToken(authRequest.getUsername());

        }catch(Exception e){
            throw e;
        }

    }
}
