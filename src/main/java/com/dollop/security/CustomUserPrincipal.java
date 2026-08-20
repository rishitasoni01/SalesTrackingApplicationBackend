package com.dollop.security;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.dollop.entity.User;

public class CustomUserPrincipal implements UserDetails {

	
	    private final User user;

	    public CustomUserPrincipal(User user) {
	        this.user = user;
	    }

	    @Override
	    public Collection<? extends GrantedAuthority>
	    getAuthorities() {

	        Set<GrantedAuthority> authorities = new HashSet<>();

	        user.getRole().forEach(role -> {

	            authorities.add(
	                new SimpleGrantedAuthority(
	                    "ROLE_" + role.getRoleName()
	                )
	            );

	            role.getPermission().forEach(permission -> {

	                authorities.add(
	                    new SimpleGrantedAuthority(
	                        permission.getPermissionCode()
	                    )
	                );
	            });
	        });

	        return authorities;
	    }

	    @Override
	    public String getPassword() {
	        return user.getPassword();
	    }

	    @Override
	    public String getUsername() {
	        return user.getEmail();
	    }

	    @Override
	    public boolean isEnabled() {
	        return user.getStatus();
	    }
	}

