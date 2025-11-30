package com.ecommerce.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Repository;
import com.ecommerce.app.entity.ProductEntity;
import com.ecommerce.app.entity.ProfileEntity;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long>{

	Optional<ProductEntity> findByProductTokan(String productTokan);

	boolean existsByProductTokan(String token);

	List<ProductEntity> findByProductNameContainingIgnoreCase(String productName);

	Optional<ProfileEntity> findBySellerId(Long sellerId);

	List<ProductEntity> findAllBySellerId(Long sellerId);

	List<ProductEntity> findByProductTokanContainingIgnoreCase(String productTokan);

	List<ProductEntity> findAll(Specification<ProductEntity> spec, Sort by);

	Page<ProductEntity> findAll(Specification<ProductEntity> spec, Pageable pageable);

}
