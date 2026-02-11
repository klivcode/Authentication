package com.springsecurity.sprinsecurity_ii.repository;

import com.springsecurity.sprinsecurity_ii.entity.UserCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface UserCredentialRepo extends JpaRepository<UserCredential, Long> {

   Optional<UserCredential> findByUsername(String username);
}
