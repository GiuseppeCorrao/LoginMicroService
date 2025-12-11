package com.Service.LoginMicroService.controller;

import com.Service.LoginMicroService.entities.UserEntities;
import com.Service.LoginMicroService.services.BusinessLogicService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RestController
@RequestMapping("/users")
public class LoginController {

    @Autowired
    private BusinessLogicService businessLogic;

    // GET /users/{id}
    @GetMapping("/{id}")
    public Optional<UserEntities> getUserById(@PathVariable Long id) {

        return businessLogic.getUserById(id);

    }

    // Post /users/{id}
    @PostMapping
    public void getUserById(@RequestBody UserEntities user) {

        businessLogic.createUser(user);

    }

}
