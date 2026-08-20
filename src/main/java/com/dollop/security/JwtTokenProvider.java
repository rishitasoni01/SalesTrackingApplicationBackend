package com.dollop.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtTokenProvider {
	

	    @Value("${jwt.secret}")
	    private String secret;

	    @Value("${jwt.access-expiration}")
	    private long accessExpiration;

	    public String generateAccessToken(
	            Authentication authentication) {

	        UserDetails user =
	            (UserDetails) authentication.getPrincipal();

	        Date now = new Date();

	        Date expiry =
	            new Date(now.getTime() + accessExpiration);

	        return Jwts.builder()
	                .subject(user.getUsername())
	                .issuedAt(now)
	                .expiration(expiry)
	                .id(UUID.randomUUID().toString())
	                .signWith(getSigningKey())
	                .compact();
	    }

	    private SecretKey getSigningKey() {
	        return Keys.hmacShaKeyFor(
	            secret.getBytes(StandardCharsets.UTF_8)
	        );
	    }
	}

