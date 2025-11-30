package com.ecommerce.app.serviceI;

import com.ecommerce.app.dto.CartResponse;
import com.ecommerce.app.dto.CartTotalResponse;
import com.ecommerce.app.dto.CommonIdEmailRequestDTO;
import com.ecommerce.app.dto.ProductAddToCartDTO;

public interface CartServiceI {
	void productAddToCart(ProductAddToCartDTO requestDto);
	void itemQuantityIncrease(CommonIdEmailRequestDTO requestDTO);
	void itemQuantityDecrease(CommonIdEmailRequestDTO requestDTO);
	void removeCart(CommonIdEmailRequestDTO requestDTO);
	CartResponse getAllCartData(String email, Integer page, Integer size, String sort);
	CartTotalResponse getCartTotal(String email);
}
