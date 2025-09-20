package com.testlab.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testlab.demo.entity.Passport;

public interface PassportRepository extends JpaRepository<Passport, Integer>{
	

}
