package com.snk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.snk.entity.Update;

public interface UpdateRepository extends JpaRepository<Update, Integer> {
	List<Update> findAllByOrderByIdDesc();
}