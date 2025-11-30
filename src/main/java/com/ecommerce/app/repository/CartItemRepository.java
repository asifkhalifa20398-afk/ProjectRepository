package com.ecommerce.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.app.entity.CartItemEntity;

@Repository
public interface CartItemRepository extends JpaRepository<CartItemEntity, Long>{

	Optional<CartItemEntity> findByCartIdAndProductId(Long cartId, Long productId);

	Page<CartItemEntity> findByCartId(Long cartId, Pageable pageable);

	List<CartItemEntity> findByCartId(Long cartId);

}
