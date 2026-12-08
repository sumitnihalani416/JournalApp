package com.mericompany.journalappp.controller;

import com.mericompany.journalappp.Entity.User;
import com.mericompany.journalappp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
    @RequestMapping("/users")//mapping
public class UserController {

    @Autowired
    private UserService userService;
//   no need when every user has their login credential and only admin has getall
//    @GetMapping
//    public List<User> getAllUsers() {
//        return userService.getAll();
//    }

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userinDB = userService.findByUserName(userName);
            userinDB.setUserName(user.getUserName());
            userinDB.setPassword(user.getPassword());
            userService.saveUser(userinDB);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deletejournalEntryByUserName(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        userService.deleteEntry(userName);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
