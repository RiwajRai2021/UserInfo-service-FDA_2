package com.project.userinfo.controller;

import com.project.userinfo.dto.UserDTO;
import com.project.userinfo.model.Users;
import com.project.userinfo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/fetchUserById/{id}")
    public Users fetchUserById(@PathVariable Long id) {
        return userService.findByUserId(id);
    }
}
