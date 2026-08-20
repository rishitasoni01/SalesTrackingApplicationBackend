package com.dollop.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.dollop.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom user query methods can be defined here
	
	@Query("""
		       SELECT COUNT(u) > 0
		       FROM User u
		       JOIN u.role r
		       WHERE r.id = :roleId
		       """)
		boolean existsUserWithRole(@Param("roleId") Long roleId);
	
	
	User findByIdAndStatusTrue(Long id);


	Optional<User> findByEmail(String email);
}
