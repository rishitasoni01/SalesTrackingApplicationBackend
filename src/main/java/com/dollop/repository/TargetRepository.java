package com.dollop.repository;

import com.dollop.entity.Target;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TargetRepository extends JpaRepository<Target, Long> {
    // Custom target query methods can be defined here
}
