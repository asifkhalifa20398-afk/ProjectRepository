package com.ecommerce.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.app.entity.ProfileEntity;

@Repository
public interface ProfileRepository extends JpaRepository<ProfileEntity, Integer>{

	Optional<ProfileEntity> findByEmail(String email);

	Optional<ProfileEntity> findByUsernameIgnoreCase(String username);

	Optional<ProfileEntity> findByMobileNumber(String mobileNumber);
	
}