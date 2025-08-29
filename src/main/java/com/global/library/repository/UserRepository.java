package com.global.library.repository;

import com.global.library.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA ستنفذ هذه الدالة تلقائياً
    Optional<User> findByUsername(String username);
}
