package com.dollop.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dollop.dto.request.RoleRequest;
import com.dollop.dto.response.RoleResponse;
import com.dollop.entity.Role;
import com.dollop.repository.RoleRepository;
import com.dollop.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {
	@Autowired
	private RoleRepository roleRepo;
	
	@Autowired
	private ModelMapper modelMapper;

	public List<RoleResponse> getAllRoles() {

		List<RoleResponse> roleList = roleRepo.findAll().stream().map(role -> modelMapper.map(role, RoleResponse.class))
				.toList();

		return roleList;
	}

}
