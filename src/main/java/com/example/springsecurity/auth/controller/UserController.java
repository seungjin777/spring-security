package com.example.springsecurity.auth.controller;

import com.example.springsecurity.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //홈
    @GetMapping("/")
    public String home(){
        return "index";
    }

    // 회원가입 페이지
    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    // 회원가입 처리
    @PostMapping("/register")
    public String register(String username, String password, String email){
        userService.register(username, password, email);
        return "redirect:/login";
    }

    // 로그인 페이지
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    // 홈
    @GetMapping("/home")
    public String homeAfterLogin() {
        return "home";
    }

}
