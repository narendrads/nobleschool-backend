package com.snk.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.snk.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
	// Filter by status
	List<Application> findByStatus(String status);

	// Filter by class + status
	List<Application> findByClassAppliedContainingIgnoreCaseAndStatus(String classApplied, String status);

	// Filter by date + status
	List<Application> findByAppliedDateAndStatus(LocalDate appliedDate, String status);

	// Filter all three
	List<Application> findByClassAppliedContainingIgnoreCaseAndAppliedDateAndStatus(
	    String classApplied, LocalDate appliedDate, String status);

	List<Application> findByClassAppliedContainingIgnoreCase(String classApplied);

	List<Application> findByAppliedDate(LocalDate appliedDate);
	
	}