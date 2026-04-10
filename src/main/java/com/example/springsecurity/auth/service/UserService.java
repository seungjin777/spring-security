package com.example.springsecurity.auth.service;

import com.example.springsecurity.auth.entity.Role;
import com.example.springsecurity.auth.entity.User;
import com.example.springsecurity.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(String username, String password, String email){
        if(userRepository.existsByUsername(username)){
            throw new IllegalArgumentException("이미 사용중인 아이디입니다.");
        }

        if(userRepository.existsByEmail(email)){
            throw new IllegalArgumentException("이미 사용중인 이메일입니다.");
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password)); // 비밀번호 저장은 절대 평문으로 저장 X!! --> 암호화
        user.setRole(Role.ROLE_USER);

        userRepository.save(user);
    }
}
