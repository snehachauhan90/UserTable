package com.demo.user.repository;

import com.demo.user.entity.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // check email exists
    boolean existsByEmail(String email);

    // check phone exists
    boolean existsByPhoneNo(String phoneNo);

    // check either email OR phone
    boolean existsByEmailOrPhoneNo(String email, String phoneNo);
    
    Optional<User> findById(Long id);
    
    Optional<User> findByIdAndEmail(Long id, String email);

	Optional<User> findByUsername(String username);
	
	Optional<User> findByEmailAndPassword(String email, String password);
}
