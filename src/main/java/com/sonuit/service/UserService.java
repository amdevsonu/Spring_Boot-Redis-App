package com.sonuit.service;

import java.util.Collection;

import java.util.Map;

import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.sonuit.model.User;

@Service
public class UserService {
	HashOperations<String, Integer, User> opsForHash=null;
	public UserService(RedisTemplate<String, Object> redisTemplate) {
		this.opsForHash=redisTemplate.opsForHash();
	}
	public String addUser(User user) {  //Method for store data in redis server
		opsForHash.put("USERS", user.getId(), user);
		return "User Added";
	} 
	public User getUser(Integer userId) {   //Method to get the data from redis server
		return opsForHash.get("USERS", userId);
	}
	public Collection<User> getAllUser(){   //Method to get the all the data from redis server
		Map<Integer, User> entries = opsForHash.entries("USERS");
		return entries.values();
	}
}
