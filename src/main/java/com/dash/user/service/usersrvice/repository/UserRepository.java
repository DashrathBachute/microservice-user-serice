package com.dash.user.service.usersrvice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dash.user.service.usersrvice.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

}
