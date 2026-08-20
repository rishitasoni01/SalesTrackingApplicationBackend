package com.dollop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dollop.entity.RefreshToken;

public interface RefereshTokenRepository extends JpaRepository<RefreshToken, Long> {

}
