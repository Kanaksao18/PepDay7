package com.kanak.thymeleaf.part1.repository;

import com.kanak.thymeleaf.part1.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUsername(
            String username
    );

}
