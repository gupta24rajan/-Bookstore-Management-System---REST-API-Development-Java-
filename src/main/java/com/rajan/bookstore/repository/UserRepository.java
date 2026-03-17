package com.rajan.bookstore.repository;

import com.rajan.bookstore.entity.Role;
import com.rajan.bookstore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    long countByRole(Role role);

}
