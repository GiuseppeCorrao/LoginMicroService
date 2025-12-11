package com.Service.LoginMicroService.services;

import com.Service.LoginMicroService.entities.UserEntities;
import com.Service.LoginMicroService.repositories.UserRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BusinessLogicService {

    @Autowired
    private UserRepositories repo;


   public Optional<UserEntities> getUserById(Long id) {

        return repo.findByLoginID(id);
    }

    public void createUser(UserEntities user) {

        repo.save(user);
    }
}
