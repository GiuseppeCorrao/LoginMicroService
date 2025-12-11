package com.Service.LoginMicroService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.data.redis.autoconfigure.DataRedisAutoConfiguration;


@SpringBootApplication(exclude = DataRedisAutoConfiguration.class) /*disabilita la connessione a redis*/
public class LoginMicroServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoginMicroServiceApplication.class, args);
	}

}
