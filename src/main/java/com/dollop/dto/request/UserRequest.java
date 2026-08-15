package com.dollop.dto.request;

import java.util.Set;

import com.dollop.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
	
    private String name;
    private String email;
    private String password;
    private String phone;
   // private String status;
    private Long role;

   
}
