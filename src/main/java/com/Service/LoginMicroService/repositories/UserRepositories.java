package com.Service.LoginMicroService.repositories;

import com.Service.LoginMicroService.entities.UserEntities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepositories extends JpaRepository<UserEntities, Long> {

    Optional<UserEntities> findByLoginID(Long loginID);




}
