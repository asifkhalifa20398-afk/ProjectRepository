package com.ecommerce.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ecommerce.app.entity.OrderItemEntity;
import com.ecommerce.app.entity.ProfileEntity;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Long> {

	List<OrderItemEntity> findAllByOrderId(Long orderId);

	List<OrderItemEntity> findAll(Specification<OrderItemEntity> itemSpec);

	Optional<ProfileEntity> findByProductIdIn(List<Long> sellerProductIds);

	List<OrderItemEntity> findAllByProductIdIn(List<Long> sellerProductIds);

}
