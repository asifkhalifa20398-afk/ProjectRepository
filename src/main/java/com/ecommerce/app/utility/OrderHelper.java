package com.ecommerce.app.utility;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.ecommerce.app.dto.OrderFilterRequest;
import com.ecommerce.app.entity.OrderEntity;
import com.ecommerce.app.entity.OrderItemEntity;
import com.ecommerce.app.entity.ProductEntity;
import com.ecommerce.app.repository.ProductRepository;

import jakarta.persistence.criteria.Predicate;

@Service
public class OrderHelper {
	
	@Autowired
	ProductRepository productRepository;
	
	public static Specification<OrderEntity> filter(OrderFilterRequest req) {
		return (root, query, cb) -> {
			
			List<Predicate> predicates = new ArrayList<>();
			boolean hasFilter = false;

            if (req.getOrderId() != null) {
                predicates.add(cb.equal(root.get("orderId"), req.getOrderId()));
                hasFilter = true;
            }

            //exact match
//            if (req.getStatus() != null && !req.getStatus().isEmpty()) {
//                predicates.add(cb.equal(root.get("status"), req.getStatus()));
//                hasFilter = true;
//            }

            //contains data check
            if (req.getStatus() != null && !req.getStatus().isEmpty()) {
                predicates.add(
                    cb.like(
                        cb.lower(root.get("status")),
                        "%" + req.getStatus().toLowerCase() + "%"
                    )
                );
                hasFilter = true;
            }

            if (req.getDateFrom() != null) {
                predicates.add(cb.greaterThanOrEqualTo(
                        root.get("orderDate"), req.getDateFrom().atStartOfDay()));
                hasFilter = true;
            }

            if (req.getDateTo() != null) {
                predicates.add(cb.lessThanOrEqualTo(
                        root.get("orderDate"), req.getDateTo().atTime(23, 59, 59)));
                hasFilter = true;
            }

            if (!hasFilter) {
                return cb.conjunction(); // MATCH ALL ORDERS
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
	
	public Pageable getPageable(OrderFilterRequest req) {

	    if (req.getPage() == null || req.getSize() == null || req.getSize() == 0)
	        return Pageable.unpaged();

	    String sortField = (req.getSortField() == null) ? "orderId" : req.getSortField();
	    String sortDir = (req.getSortDir() == null) ? "desc" : req.getSortDir();

	    Sort sort = sortDir.equalsIgnoreCase("asc")
	            ? Sort.by(sortField).ascending()
	            : Sort.by(sortField).descending();

	    return PageRequest.of(req.getPage(), req.getSize(), sort);
	}
	
	public  Specification<OrderItemEntity> itemFilter(OrderFilterRequest req) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();
            boolean hasFilter = false;

            // Filter by OrderItem ID
            if (req.getOrderItemId() != null) {
                predicates.add(cb.equal(root.get("orderItemId"), req.getOrderItemId()));
                hasFilter = true;
            }

            // Filter by Product Name (NO JOIN – Search in ProductEntity)
            if (req.getProductName() != null && !req.getProductName().isEmpty()) {
            	
            	List<ProductEntity> entities = productRepository.findByProductNameContainingIgnoreCase(req.getProductName());

            	List<Long> productIds = new ArrayList<>();

            	for(ProductEntity entity : entities) {
            		productIds.add(entity.getProductId());
            	}


                if (!productIds.isEmpty()) {
                    predicates.add(root.get("productId").in(productIds));
                    hasFilter = true;
                } else {
                    // If no product matches name → force no result
                    predicates.add(cb.equal(root.get("productId"), -1L));
                }
            }
            
            // Filter by Product Name (NO JOIN – Search in ProductEntity)
            if (req.getProductTokan() != null && !req.getProductTokan().isEmpty()) {
            	
            	List<ProductEntity> entities = productRepository.findByProductTokanContainingIgnoreCase(req.getProductTokan());

            	List<Long> productIds = new ArrayList<>();

            	for(ProductEntity entity : entities) {
            		productIds.add(entity.getProductId());
            	}


                if (!productIds.isEmpty()) {
                    predicates.add(root.get("productId").in(productIds));
                    hasFilter = true;
                } else {
                    // If no product matches name → force no result
                    predicates.add(cb.equal(root.get("productId"), -1L));
                }
            }

            // If no item-related filters provided → return all items
            if (!hasFilter) {
                return cb.conjunction();
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

}
