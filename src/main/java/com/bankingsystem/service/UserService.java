package com.bankingsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bankingsystem.entity.User;
import com.bankingsystem.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User saveUser(User user)
    {
        return userRepository.save(user);
    }

    public User login(String username,
                      String password)
    {
        User user =
                userRepository.findByUsername(username);

        if(user != null &&
           user.getPassword().equals(password))
        {
            return user;
        }

        return null;
    }
}