package com.dollop.service;

import java.util.List;

import com.dollop.dto.request.UserRequest;
import com.dollop.dto.response.UserResponse;

public interface UserService {
	// UserService methods will be declared here
	public List<UserResponse> getAllUsers();

	public UserResponse getUserById(Long userId);

	
	public UserResponse updateUser(UserRequest userRequest, Long userID);
	public UserResponse createUser(UserRequest userRequest);

	public void softDeleted(Long userID);
}
