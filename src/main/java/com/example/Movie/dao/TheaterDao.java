package com.example.Movie.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Movie.entity.Theater;

import jakarta.transaction.Transactional;

@Repository
public interface TheaterDao extends JpaRepository<Theater, String> {
	
	@Modifying
	@Transactional
	@Query(value = "insert into theater (address,name,phone) values(?1,?2,?3)", nativeQuery = true)
	public void add(String address,String name,String phone);
	
	
}
