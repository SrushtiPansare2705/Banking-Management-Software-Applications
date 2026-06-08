package com.bankingsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.bankingsystem.entity.User;
import com.bankingsystem.service.UserService;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String homePage()
    {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage(Model model)
    {
        model.addAttribute("user",
                new User());

        return "login";
    }

    @PostMapping("/loginUser")
    public String loginUser(
            @ModelAttribute("user") User user)
    {
        User validUser =
                userService.login(
                        user.getUsername(),
                        user.getPassword());

        if(validUser != null)
        {
            if(validUser.getRole()
                    .equals("ADMIN"))
            {
                return "redirect:/allCustomers";
            }
            else
            {
                return "redirect:/customerPage";
            }
        }

        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model)
    {
        model.addAttribute("user",
                new User());

        return "registration";
    }

    @PostMapping("/saveUser")
    public String saveUser(
            @ModelAttribute("user") User user)
    {
        userService.saveUser(user);

        return "redirect:/login";
    }

    @GetMapping("/customerPage")
    public String customerPage()
    {
        return "customer";
    }
}