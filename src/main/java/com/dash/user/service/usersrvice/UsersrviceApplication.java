package com.dash.user.service.usersrvice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class UsersrviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UsersrviceApplication.class, args);
	}

}
