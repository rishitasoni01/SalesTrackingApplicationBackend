package com.dollop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dollop.dto.response.RoleResponse;
import com.dollop.service.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    // Role management endpoints will be implemented here
	@Autowired
	private RoleService roleService;
	@GetMapping("/allRole")
	public ResponseEntity<List<RoleResponse>>getAllRoles(){
		List<RoleResponse> roleList= roleService.getAllRoles();
		
		return new ResponseEntity<>(roleList,HttpStatus.OK);
	}
}
