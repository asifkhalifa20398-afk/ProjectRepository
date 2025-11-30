package com.ecommerce.app.helper;

import org.springframework.stereotype.Service;

import com.ecommerce.app.dto.ProductResponseToSellerDTO;
import com.ecommerce.app.dto.ProductResponseToUserDTO;
import com.ecommerce.app.entity.ProductEntity;

@Service
public class ProductHelper {
	
	public ProductResponseToSellerDTO convertToSellerResponseDTO(ProductEntity p) {
		ProductResponseToSellerDTO dto = new ProductResponseToSellerDTO();
		dto.setProductId(p.getProductId());
	    dto.setProductTokan(p.getProductTokan());
	    dto.setProductName(p.getProductName());
	    dto.setPrice(p.getPrice());
	    dto.setStock(p.getStock());
	    dto.setCreatedDateTime(p.getCreatedDateTime());
	    dto.setDisabled(p.getDisabled());
	    dto.setIsOutOfStock(p.getIsOutOfStock());
	    return dto;
	}

	public ProductResponseToUserDTO convertToUserResponseDTO(ProductEntity p) {
		ProductResponseToUserDTO dto = new ProductResponseToUserDTO();
		dto.setProductName(p.getProductName());
	    dto.setPrice(p.getPrice());
	    dto.setStock(p.getStock());
	    dto.setIsOutOfStock(p.getIsOutOfStock());
	    return dto;
	}
}