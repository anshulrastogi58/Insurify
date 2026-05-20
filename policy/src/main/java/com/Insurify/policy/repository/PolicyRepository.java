package com.Insurify.policy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.Insurify.policy.model.Policy;

@Repository
public interface PolicyRepository extends CrudRepository<Policy, Integer> , JpaRepository<Policy, Integer>{
	
	public List<Policy> findByUserId(Integer userId);
}
