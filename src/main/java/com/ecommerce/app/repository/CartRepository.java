package com.ecommerce.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.app.entity.CartEntity;

@Repository
public interface CartRepository extends JpaRepository<CartEntity, Long>{

	Optional<CartEntity> findByProfileId(Long profileId);

}
