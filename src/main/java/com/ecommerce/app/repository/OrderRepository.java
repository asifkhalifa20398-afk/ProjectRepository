package com.ecommerce.app.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ecommerce.app.entity.OrderEntity;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

	Page<OrderEntity> findAll(Specification<OrderEntity> spec, Pageable pageable);

	List<OrderEntity> findAll(Specification<OrderEntity> spec, Sort by);

	List<OrderEntity> findAll(Specification<OrderEntity> spec);

}
