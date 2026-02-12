//package com.springsecurity.sprinsecurity_ii.service;
//
//
//import com.springsecurity.sprinsecurity_ii.entity.Role;
//import com.springsecurity.sprinsecurity_ii.entity.UserCredential;
//import com.springsecurity.sprinsecurity_ii.repository.UserCredentialRepo;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//@Component
//public class AdminUsernameInit {
//
//    @Bean
//    public CommandLineRunner createAdminUser(UserCredentialRepo userCredentialRepo,
//                                             PasswordEncoder passwordEncoder) {
//        return args -> {
//            if(userCredentialRepo.findByUsername("admin").isEmpty()) {
//                UserCredential userCredential = new UserCredential();
//                userCredential.setUsername("admin");
//                userCredential.setPassword(passwordEncoder.encode("admin"));
//                userCredential.setRole(Role.ADMIN);
//                userCredentialRepo.save(userCredential);
//                System.out.println("Default Admin Username: " + userCredential.getUsername());
//            }
//
//            if(userCredentialRepo.findByUsername("user").isEmpty()) {
//                UserCredential userCredential = new UserCredential();
//                userCredential.setUsername("user");
//                userCredential.setPassword(passwordEncoder.encode("user"));
//                userCredential.setRole(Role.USER);
//                userCredentialRepo.save(userCredential);
//                System.out.println("Default User Username: " + userCredential.getUsername());
//            }
//        };
//    }
//}
