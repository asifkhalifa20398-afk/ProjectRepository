package com.ecommerce.app.serviceI;

import java.util.List;

import com.ecommerce.app.dto.ProductDisableRequestDTO;
import com.ecommerce.app.dto.ProductResponseToSellerDTO;
import com.ecommerce.app.dto.ProductResponseToUserDTO;
import com.ecommerce.app.dto.ProductSaveRequestDTO;
import com.ecommerce.app.entity.ProductEntity;

public interface ProductServiceI {
	ProductEntity saveProductData(ProductSaveRequestDTO requestDTO);
	ProductEntity getProductById(Long productId);
	ProductEntity getProductByToken(String productTokan);
	void disableProduct(ProductDisableRequestDTO requestDTO);
	List<ProductResponseToSellerDTO> getAllProductsForSeller(String email, Long productId, String productName,
			String productTokan, Long priceFrom, Long priceTo, String dateFrom, String dateTo, Integer page,
			Integer size, String sort);
	List<ProductResponseToUserDTO> getAllProductsForUser(String productName, Long priceFrom, Long priceTo,
			Integer pageNum, Integer pageSize, String sort);
}
