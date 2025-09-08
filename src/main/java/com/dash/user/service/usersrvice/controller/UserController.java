package com.dash.user.service.usersrvice.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dash.user.service.usersrvice.entity.User;
import com.dash.user.service.usersrvice.serviceimpl.UserServiceImpl;
import com.dash.user.service.usersrvice.services.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired 
	private UserService userService;
	
	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@PostMapping
	public ResponseEntity<User> saveUser(@RequestBody User user) {
	   User user2 = userService.save(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user2);
	}
	
	int retryCount = 1;
	
	@GetMapping("/{userId}")
//	@CircuitBreaker(name = "ratingHotelCircuitBreaker",fallbackMethod = "ratingHotelFallbackMothod")
//	@Retry(name = "ratingHotelServiceRetry",fallbackMethod = "ratingHotelFallbackMothod")
	@RateLimiter(name = "userRateLimiter",fallbackMethod ="ratingHotelFallbackMothod")
	public ResponseEntity<User> getSingleUser(@PathVariable String userId){
		logger.info("retry count {}",retryCount);
		retryCount++;
		User user = userService.getUser(userId);
	   return ResponseEntity.ok(user);
	}
	
	public ResponseEntity<User> ratingHotelFallbackMothod(String userId,Exception ex){
		logger.info("Fallback is executed becouse the other service is down {}",ex.getMessage());
		User user = User.builder().email("dash.bachute@gmail.com").build();
		return new ResponseEntity<>(user,HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getAllUser(){
		List<User> users = userService.getAllUser();
		return ResponseEntity.ok(users);
	}
	
	
	
	
}
