package com.example.springsecurity.auth.repository;

import com.example.springsecurity.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username); //로그인시 사용자 조회

    boolean existsByUsername(String username); // 중복 체크

    boolean existsByEmail(String email); // 중복 체크
}
