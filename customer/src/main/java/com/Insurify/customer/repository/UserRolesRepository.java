package com.Insurify.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Insurify.customer.model.UserRoles;

@Repository
public interface UserRolesRepository extends JpaRepository<UserRoles, String> {

}
