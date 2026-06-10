package com.niit.joblink.repository;

import com.niit.joblink.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // This provides the dynamic query execution required by your authentication scheme
    Optional<User> findByUsername(String username);
}