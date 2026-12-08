package com.mericompany.journalappp.controller;

import com.mericompany.journalappp.Entity.User;
import com.mericompany.journalappp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @PostMapping("/create-user")
    public void createUser(@RequestBody User user) {
        userService.saveNewEntry(user);
    }

    @GetMapping("/health-check")
    public String healthcheck(){
        return "Ok";
    }
}
