package com.dollop.repository;

import com.dollop.entity.Deal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DealRepository extends JpaRepository<Deal, Long> {

	boolean existsByLeadId(Long leadId);
    // Custom deal query methods can be defined here
}
