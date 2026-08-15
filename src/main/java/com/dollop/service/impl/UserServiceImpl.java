package com.dollop.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dollop.dto.request.UserRequest;
import com.dollop.dto.response.UserResponse;
import com.dollop.entity.Role;
import com.dollop.entity.User;
import com.dollop.repository.RoleRepository;
import com.dollop.repository.UserRepository;
import com.dollop.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepo;
	@Autowired
	private ModelMapper modelMapper;

	// @Lazy
//	@Autowired
	// private Set<Role> roles;
	// Set<Role> roles= new HashSet<>();
	@Autowired
	private RoleRepository roleRepo;

	public UserResponse createUser(UserRequest userRequest) {

		Long superAdminRoleId = 1L;

		if (userRepo.existsUserWithRole(superAdminRoleId)) {
			if (userRequest.getRole().equals(superAdminRoleId)) {
				throw new RuntimeException("Super Admin already exists.");
			}
		}
		User user = modelMapper.map(userRequest, User.class);

		Long roleId = userRequest.getRole();

		Role role = roleRepo.findById(roleId).orElseThrow(() -> new RuntimeException("role doesn't exist"));
		// UserRole userRole= new UserRole();
		Set<Role> roles = new HashSet<>();
		roles.add(role);
		user.setRole(roles);
		User saveUser = userRepo.save(user);

		UserResponse map = modelMapper.map(saveUser, UserResponse.class);

		return map;
	}

	public UserResponse updateUser(UserRequest userRequest, Long userId) {
		Long superAdminRoleId = 1L;

		if (userRepo.existsUserWithRole(superAdminRoleId)) {
			if (userRequest.getRole().equals(superAdminRoleId)) {
				throw new RuntimeException("Super Admin already exists.");
			}
		}
		User user = modelMapper.map(userRequest, User.class);
		user.setId(userId);
		Long roleId = userRequest.getRole();
		Role role = roleRepo.findById(roleId).orElseThrow(() -> new RuntimeException("role doesn't exist"));
		Set<Role> roles = new HashSet<>();
		roles.add(role);
		user.setRole(roles);
		User saveUser = userRepo.save(user);
		UserResponse map = modelMapper.map(saveUser, UserResponse.class);
		return map;

	}

	public void softDeleted(Long userId) {
		User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("user doesn't exist"));
		user.setStatus(false);
		userRepo.save(user);

	}

	public UserResponse getUserById(Long userId) {
		User user = userRepo.findByIdAndStatusTrue(userId);
		if (user == null) {
			throw new RuntimeException("user doesn't exist");
		}
		System.out.println(user);
		return modelMapper.map(user, UserResponse.class);

	}

	public List<UserResponse> getAllUsers() {

		List<UserResponse> userList = userRepo.findAll().stream().map(user -> modelMapper.map(user, UserResponse.class))
				.toList();
		return userList;

	}

}
