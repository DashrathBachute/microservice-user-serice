package com.dash.user.service.usersrvice.serviceimpl;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.dash.user.service.usersrvice.entity.Hotel;
import com.dash.user.service.usersrvice.entity.Rating;
import com.dash.user.service.usersrvice.entity.User;
import com.dash.user.service.usersrvice.exception.ResourceNotFoundException;
import com.dash.user.service.usersrvice.feign.services.HotelService;
import com.dash.user.service.usersrvice.repository.UserRepository;
import com.dash.user.service.usersrvice.services.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RestTemplate restTemplate;

	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
	
	@Autowired
	private HotelService hotelService;

	@Override
	public User save(User user) {
		String uuid = UUID.randomUUID().toString();
		user.setUserId(uuid);
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUser() {
		return userRepository.findAll();
	}

	@Override
	public User getUser(String userId) {
		User user = userRepository.findById(userId).orElseThrow(
				() -> new ResourceNotFoundException("User with give id is not found on the Server " + userId));
		Rating[] ratingArr = restTemplate.getForObject("http://RATING-SERVICE/ratings/userId/" + userId,
				Rating[].class);

		List<Rating> rating = Arrays.stream(ratingArr).toList();

		logger.info("{} ", rating);

		List<Rating> ratingList = rating.stream().map(ratings -> {

//			ResponseEntity<Hotel> hotelen = restTemplate
//					.getForEntity("http://HOTEL-SERVICE/hotels/" + ratings.getHotelId(), Hotel.class);
//			Hotel hotel = hotelen.getBody();
			Hotel hotel = hotelService.getHotel(ratings.getHotelId());
			logger.info("Response from the Hotel Service {}", hotel);
			ratings.setHotel(hotel);
			return ratings;
		}).collect(Collectors.toList());

		user.setRating(ratingList);
		return user;
	}

}
