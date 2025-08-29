package com.example.bfhl.repository;

import com.example.bfhl.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // no need to write SQL, JPA provides default CRUD methods
}
