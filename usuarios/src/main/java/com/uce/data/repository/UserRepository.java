package com.uce.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import java.util.List;

import com.uce.data.entities.db.UserEntityDB;

@Repository
public interface UserRepository extends JpaRepository<UserEntityDB, Integer> {

    @Query("SELECT u FROM UserEntityDB u WHERE u.userId = ?1")
    Optional<UserEntityDB> findByUserId(String userId);

    @Query("SELECT u FROM UserEntityDB u WHERE u.email = ?1")
    Optional<UserEntityDB> findByEmail(String email);

    @Query("SELECT u FROM UserEntityDB u")
    public List<UserEntityDB> findAllPaging(Pageable pageable);

}