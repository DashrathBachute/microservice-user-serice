package com.dash.user.service.usersrvice.feign.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.dash.user.service.usersrvice.entity.Hotel;

@FeignClient(name = "HOTEL-SERVICE")
public interface HotelService {

	@GetMapping("/hotels/{hotels}")
	Hotel getHotel(@PathVariable("hotels") String hotels);
	
}
