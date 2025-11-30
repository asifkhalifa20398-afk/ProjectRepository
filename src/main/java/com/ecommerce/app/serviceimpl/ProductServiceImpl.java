package com.ecommerce.app.serviceimpl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import jakarta.persistence.criteria.Predicate; // IMPORTANT: JPA Predicate
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.ecommerce.app.dto.ProductDisableRequestDTO;
import com.ecommerce.app.dto.ProductResponseToSellerDTO;
import com.ecommerce.app.dto.ProductResponseToUserDTO;
import com.ecommerce.app.dto.ProductSaveRequestDTO;
import com.ecommerce.app.entity.ProductEntity;
import com.ecommerce.app.entity.ProfileEntity;
import com.ecommerce.app.helper.ProductHelper;
import com.ecommerce.app.repository.ProductRepository;
import com.ecommerce.app.repository.ProfileRepository;
import com.ecommerce.app.serviceI.ProductServiceI;
import com.ecommerce.app.utility.CommonFunction;

@Service
public class ProductServiceImpl implements ProductServiceI {
	
	@Autowired
	ProductRepository productRepository;
	
	@Autowired
	ProfileRepository profileRepository;
	
	@Autowired
	CommonFunction commonFunction;
	
	@Autowired
	ProductHelper productHelper;

	@Override
	public ProductEntity saveProductData(ProductSaveRequestDTO requestDTO) {
		
		Optional<ProfileEntity> user = profileRepository.findByEmail(requestDTO.getEmail());
		if(!user.isPresent()) {
			throw new RuntimeException("User not found with email: " + requestDTO.getEmail());
		}

		ProductEntity product = new ProductEntity();
		String tokan = commonFunction.generateUniqueProductToken();
		product.setProductTokan(tokan);
		product.setProductName(requestDTO.getProductName());
		product.setPrice(requestDTO.getPrice());
		product.setStock(requestDTO.getStock());
		product.setSellerId(user.get().getProfileId());
		product.setCreatedDateTime(LocalDateTime.now());

		return productRepository.save(product);
	}

	@Override
	public ProductEntity getProductById(Long productId) {
		Optional<ProductEntity> entity = productRepository.findById(productId);
		if(!entity.isPresent()) {
			throw new RuntimeException("Product Data Not Found..");
		}
		return entity.get();
	}

	@Override
	public ProductEntity getProductByToken(String productTokan) {
		Optional<ProductEntity> entity = productRepository.findByProductTokan(productTokan);
		if(!entity.isPresent()) {
			throw new RuntimeException("Product Data Not Found..");
		}
		return entity.get();
	}

	@Override
	public void disableProduct(ProductDisableRequestDTO requestDTO) {
		Optional<ProductEntity> entity = productRepository.findById(requestDTO.getProductId());
		if(!entity.isPresent()) {
			throw new RuntimeException("Product Data Not Found..");
		}
		entity.get().setDisabled(requestDTO.getIsDisable());
		productRepository.save(entity.get());		
	}

	@Override
	public List<ProductResponseToSellerDTO> getAllProductsForSeller(String email, Long productId, String productName,
			String productTokan, Long priceFrom, Long priceTo, String dateFrom, String dateTo, Integer page,
			Integer size, String sort) {
		// STEP 1: Get Seller profileId
	    ProfileEntity seller = profileRepository.findByEmail(email.trim())
	            .orElseThrow(() -> new RuntimeException("Seller not found"));

	    Long sellerId = seller.getProfileId();

	    // STEP 2: Build Specification
	    Specification<ProductEntity> spec = (root, query, cb) -> {

	    	List<Predicate> predicates = new ArrayList<Predicate>();

	        predicates.add(cb.equal(root.get("sellerId"), sellerId));

	        if (productId != null) {
	            predicates.add(cb.equal(root.get("productId"), productId));
	        }

	        if (productName != null && !productName.trim().isEmpty()) {
	            predicates.add(cb.like(cb.lower(root.get("productName")),
	                    "%" + productName.toLowerCase() + "%"));
	        }

	        if (productTokan != null && !productTokan.trim().isEmpty()) {
	            predicates.add(cb.like(cb.lower(root.get("productTokan")),
	                    "%" + productTokan.toLowerCase() + "%"));
	        }

	        if (priceFrom != null && priceTo != null) {
	            predicates.add(cb.between(root.get("price"), priceFrom, priceTo));
	        } else if (priceFrom != null) {
	            predicates.add(cb.greaterThanOrEqualTo(root.get("price"), priceFrom));
	        } else if (priceTo != null) {
	            predicates.add(cb.lessThanOrEqualTo(root.get("price"), priceTo));
	        }

	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	        if (dateFrom != null && dateTo != null) {
	            LocalDateTime d1 = LocalDateTime.parse(dateFrom + " 00:00:00", formatter);
	            LocalDateTime d2 = LocalDateTime.parse(dateTo + " 23:59:59", formatter);
	            predicates.add(cb.between(root.get("createdDateTime"), d1, d2));
	        } else if (dateFrom != null) {
	            LocalDateTime d1 = LocalDateTime.parse(dateFrom + " 00:00:00", formatter);
	            predicates.add(cb.greaterThanOrEqualTo(root.get("createdDateTime"), d1));
	        } else if (dateTo != null) {
	            LocalDateTime d2 = LocalDateTime.parse(dateTo + " 23:59:59", formatter);
	            predicates.add(cb.lessThanOrEqualTo(root.get("createdDateTime"), d2));
	        }

	        return cb.and(predicates.toArray(new Predicate[0]));
	    };

	    List<ProductEntity> productEntities;

	    // STEP 3: Handle Pagination
	    if (size == null || size == 0) {
	        productEntities = productRepository.findAll(
	                spec,
	                Sort.by(Sort.Direction.fromString(sort), "productId")
	        );
	    } else {
	        Pageable pageable = PageRequest.of(
	                page, size,
	                Sort.by(Sort.Direction.fromString(sort), "productId")
	        );

	        Page<ProductEntity> pageResult = productRepository.findAll(spec, pageable);
	        productEntities = pageResult.getContent();
	    }

	    // STEP 4: Convert to DTO
	    List<ProductResponseToSellerDTO> dtoList = new ArrayList<>();

	    for (ProductEntity p : productEntities) {
	        dtoList.add(productHelper.convertToSellerResponseDTO(p));
	    }
	    return dtoList;
	}

	@Override
	public List<ProductResponseToUserDTO> getAllProductsForUser(String productName, Long priceFrom, Long priceTo,
			Integer pageNum, Integer pageSize, String sort) {
		Specification<ProductEntity> spec = (root, query, cb) -> {
	        List<Predicate> predicates = new ArrayList<>();

	        // Only non-disabled products
	        predicates.add(cb.isFalse(root.get("disabled")));

	        // Product Name filter
	        if (productName != null && !productName.trim().isEmpty()) {
	            predicates.add(cb.like(
	                    cb.lower(root.get("productName")),
	                    "%" + productName.toLowerCase() + "%"
	            ));
	        }

	        // Price filter
	        if (priceFrom != null && priceTo != null) {
	            predicates.add(cb.between(root.get("price"), priceFrom, priceTo));
	        } else if (priceFrom != null) {
	            predicates.add(cb.greaterThanOrEqualTo(root.get("price"), priceFrom));
	        } else if (priceTo != null) {
	            predicates.add(cb.lessThanOrEqualTo(root.get("price"), priceTo));
	        }

	        return cb.and(predicates.toArray(new Predicate[0]));
	    };

	    // PAGINATION
	    List<ProductEntity> entities;

	    if (pageSize == null || pageSize == 0) {
	        // Return all without paging
	        entities = productRepository.findAll(spec,
	                Sort.by(Sort.Direction.fromString(sort), "productId")
	        );

	    } else {
	        Pageable pageable = PageRequest.of(
	                pageNum,
	                pageSize,
	                Sort.by(Sort.Direction.fromString(sort), "productId")
	        );

	        Page<ProductEntity> pageResult = productRepository.findAll(spec, pageable);
	        entities = pageResult.getContent();
	    }

	    // Convert to DTO
	    List<ProductResponseToUserDTO> dtoList = new ArrayList<>();
	    for (ProductEntity p : entities) {
	        dtoList.add(productHelper.convertToUserResponseDTO(p));
	    }
	    return dtoList;
	}
}