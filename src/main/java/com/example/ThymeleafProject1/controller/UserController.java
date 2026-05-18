package com.example.ThymeleafProject1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.ThymeleafProject1.entity.User;
import com.example.ThymeleafProject1.service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage(Model model) {

        model.addAttribute("user", new User());

        return "login";
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute User user) {

        userService.saveUser(user);

        return "success";
    }
}