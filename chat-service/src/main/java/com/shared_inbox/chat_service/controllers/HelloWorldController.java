package com.shared_inbox.chat_service.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shared_inbox.chat_service.repository.UserRepository;
import com.shared_inbox.model.User;

@RestController
public class HelloWorldController {
    UserRepository userRepository;
    @GetMapping("/")
    public String index() {
        this.userRepository.save(new User());
        return "hello";
    }
}
