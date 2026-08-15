package com.dollop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dollop.dto.request.UserRequest;
import com.dollop.dto.response.UserResponse;
import com.dollop.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	@Autowired
	private UserService userService;

	@PostMapping("/save")
	public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest userRequest) {

		UserResponse response = userService.createUser(userRequest);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping("/users")
	public ResponseEntity<List<UserResponse>> getAllUsers() {

		List<UserResponse> response = userService.getAllUsers();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping("/users/{userID}")
	public ResponseEntity<UserResponse> getUserById(@PathVariable Long userID) {

		UserResponse response = userService.getUserById(userID);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PutMapping("/users")
	public ResponseEntity<UserResponse> updateUser(@RequestBody UserRequest userRequest, @RequestParam Long userId) {

		UserResponse response = userService.updateUser(userRequest, userId);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@DeleteMapping("/users/{userID}")
	public ResponseEntity<String> deleteUser(@PathVariable Long userID) {

		userService.softDeleted(userID);
		return ResponseEntity.ok("user deleted succesfully");
	}

}
