package com.hcl.auth.repository;

import com.hcl.auth.entity.User;
import com.hcl.auth.enums.Role;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u WHERE u.roleEntity.roleName = :role")
    List<User> findByRole(@Param("role") Role role);

    List<User> findByActiveTrue();

    @Query("SELECT COUNT(u) FROM User u WHERE u.roleEntity.roleName = :role")
    long countByRole(@Param("role") Role role);
}