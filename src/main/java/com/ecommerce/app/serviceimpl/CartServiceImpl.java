package com.ecommerce.app.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.ecommerce.app.dto.CartItemResponse;
import com.ecommerce.app.dto.CartResponse;
import com.ecommerce.app.dto.CartTotalResponse;
import com.ecommerce.app.dto.CommonIdEmailRequestDTO;
import com.ecommerce.app.dto.ProductAddToCartDTO;
import com.ecommerce.app.dto.ProductResponse;
import com.ecommerce.app.entity.CartEntity;
import com.ecommerce.app.entity.CartItemEntity;
import com.ecommerce.app.entity.ProductEntity;
import com.ecommerce.app.entity.ProfileEntity;
import com.ecommerce.app.repository.CartItemRepository;
import com.ecommerce.app.repository.CartRepository;
import com.ecommerce.app.repository.ProductRepository;
import com.ecommerce.app.repository.ProfileRepository;
import com.ecommerce.app.serviceI.CartServiceI;

@Service
public class CartServiceImpl implements CartServiceI {
	
	@Autowired
	CartRepository cartRepository;
	
	@Autowired
	CartItemRepository cartItemRepository;
	
	@Autowired
	ProfileRepository profileRepository;
	
	@Autowired
	ProductRepository productRepository;

//	@Override
//	public void productAddToCart(ProductAddToCartDTO requestDto) {
//		Optional<ProfileEntity> userData = profileRepository.findByEmail(requestDto.getEmail().trim());
//		if(!userData.isPresent()) {
//			throw new RuntimeException("User Not Found..");
//		}
//		
//		Optional<ProductEntity> productData = productRepository.findByProductTokan(requestDto.getProductTokan().trim());
//		if(!productData.isPresent()) {
//			throw new RuntimeException("Product Data Not Found..");
//		}
//		
//		Optional<CartEntity> cartCheck = cartRepository.findByProfileId(userData.get().getProfileId());
//		
//		CartEntity cart;
//		
//		if(cartCheck.isPresent()) {
//			cart = cartCheck.get(); 
//		} else {
//			cart = new CartEntity();
//			cart.setProfileId(userData.get().getProfileId());
//			cart = cartRepository.save(cart);
//		}
//
//		Optional<CartItemEntity> cartItemCheck = cartItemRepository.findByCartIdAndProductId(cart.getCartId(), productData.get().getProductId());
//		
//        CartItemEntity cartItem;
//        
//        if(!cartItemCheck.isPresent()) {
//        	cartItem = new CartItemEntity();
//            cartItem.setCartId(cart.getCartId());
//            cartItem.setProductId(productData.get().getProductId());
//            cartItem.setProductTokan(productData.get().getProductTokan());
//            cartItem.setQuantity(requestDto.getQuantity());
//            cartItem.setAddedDateTime(LocalDateTime.now());
//        } else {
//        	cartItem = cartItemCheck.get();  
//        	cartItem.setQuantity(cartItemCheck.get().getQuantity() + requestDto.getQuantity());
//        }
//        cartItemRepository.save(cartItem);
//	}

	@Override
	public void productAddToCart(ProductAddToCartDTO requestDto) {

	    Optional<ProfileEntity> userData = profileRepository.findByEmail(requestDto.getEmail().trim());
	    if (!userData.isPresent()) {
	        throw new RuntimeException("User Not Found..");
	    }

	    Optional<ProductEntity> productData = productRepository.findByProductTokan(requestDto.getProductTokan().trim());
	    if (!productData.isPresent()) {
	        throw new RuntimeException("Product Data Not Found..");
	    }

	    ProductEntity product = productData.get();

	    Optional<CartEntity> cartCheck = cartRepository.findByProfileId(userData.get().getProfileId());
	    CartEntity cart;

	    if (cartCheck.isPresent()) {
	        cart = cartCheck.get();
	    } else {
	        cart = new CartEntity();
	        cart.setProfileId(userData.get().getProfileId());
	        cart = cartRepository.save(cart);
	    }

	    Optional<CartItemEntity> cartItemCheck =
	            cartItemRepository.findByCartIdAndProductId(cart.getCartId(), product.getProductId());

	    CartItemEntity cartItem;

	    int requestedQty = requestDto.getQuantity();
	    int availableStock = product.getStock();

	    if (!cartItemCheck.isPresent()) {

	        // Check if requested exceeds product stock
	        if (requestedQty > availableStock) {
	            throw new RuntimeException("Only " + availableStock + " quantity available.");
	        }

	        cartItem = new CartItemEntity();
	        cartItem.setCartId(cart.getCartId());
	        cartItem.setProductId(product.getProductId());
	        cartItem.setProductTokan(product.getProductTokan());
	        cartItem.setQuantity(requestedQty);
	        cartItem.setAddedDateTime(LocalDateTime.now());

	    } else {

	        cartItem = cartItemCheck.get();
	        int newQty = cartItem.getQuantity() + requestedQty;

	        // Validate total does not exceed stock
	        if (newQty > availableStock) {
	            throw new RuntimeException("Only " + availableStock + " quantity available.");
	        }

	        cartItem.setQuantity(newQty);
	    }

	    cartItemRepository.save(cartItem);
	}

	
//	@Override
//	public void itemQuantityIncrease(CommonIdEmailRequestDTO requestDTO) {
//		Optional<ProfileEntity> userData = profileRepository.findByEmail(requestDTO.getEmail().trim());
//		if(!userData.isPresent()) {
//			throw new RuntimeException("User Not Found..");
//		}
//		
//		Optional<CartEntity> cartData = cartRepository.findByProfileId(userData.get().getProfileId());
//		if(!cartData.isPresent()) {
//			throw new RuntimeException("Cart Not Found");
//		}
//		
//		Optional<ProductEntity> productData = productRepository.findByProductTokan(requestDTO.getProductTokan().trim());
//		if(!productData.isPresent()) {
//			throw new RuntimeException("Product Data Not Found..");
//		}
//		
//		Optional<CartItemEntity> cartItemData = cartItemRepository.findByCartIdAndProductId(cartData.get().getCartId(), productData.get().getProductId());
//		if(!cartItemData.isPresent()) {
//			throw new RuntimeException("Cart Item Not Found");
//		}
//		
//		cartItemData.get().setQuantity(cartItemData.get().getQuantity() + 1);
//		cartItemRepository.save(cartItemData.get());		
//	}
	
	@Override
	public void itemQuantityIncrease(CommonIdEmailRequestDTO requestDTO) {

	    Optional<ProfileEntity> userData = profileRepository.findByEmail(requestDTO.getEmail().trim());
	    if (!userData.isPresent()) {
	        throw new RuntimeException("User Not Found..");
	    }

	    Optional<CartEntity> cartData = cartRepository.findByProfileId(userData.get().getProfileId());
	    if (!cartData.isPresent()) {
	        throw new RuntimeException("Cart Not Found");
	    }

	    Optional<ProductEntity> productData = productRepository.findByProductTokan(requestDTO.getProductTokan().trim());
	    if (!productData.isPresent()) {
	        throw new RuntimeException("Product Data Not Found..");
	    }

	    Optional<CartItemEntity> cartItemData =
	            cartItemRepository.findByCartIdAndProductId(cartData.get().getCartId(), productData.get().getProductId());

	    if (!cartItemData.isPresent()) {
	        throw new RuntimeException("Cart Item Not Found");
	    }

	    CartItemEntity cartItem = cartItemData.get();
	    ProductEntity product = productData.get();

	    int currentQty = cartItem.getQuantity();
	    int availableStock = product.getStock();

	    //Prevent exceeding stock
	    if (currentQty + 1 > availableStock) {
	        throw new RuntimeException("Only " + availableStock + " quantity available in stock.");
	    }

	    cartItem.setQuantity(currentQty + 1);
	    cartItemRepository.save(cartItem);
	}


	@Override
	public void itemQuantityDecrease(CommonIdEmailRequestDTO requestDTO) {
		Optional<ProfileEntity> userData = profileRepository.findByEmail(requestDTO.getEmail().trim());
		if(!userData.isPresent()) {
			throw new RuntimeException("User Not Found..");
		}
		
		Optional<CartEntity> cartData = cartRepository.findByProfileId(userData.get().getProfileId());
		if(!cartData.isPresent()) {
			throw new RuntimeException("Cart Not Found");
		}
		
		Optional<ProductEntity> productData = productRepository.findByProductTokan(requestDTO.getProductTokan().trim());
		if(!productData.isPresent()) {
			throw new RuntimeException("Product Data Not Found..");
		}
		
		Optional<CartItemEntity> cartItemData = cartItemRepository.findByCartIdAndProductId(cartData.get().getCartId(), productData.get().getProductId());
		if(!cartItemData.isPresent()) {
			throw new RuntimeException("Cart Item Not Found");
		}
	
		if (cartItemData.get().getQuantity() > 1) {
			cartItemData.get().setQuantity(cartItemData.get().getQuantity() - 1);
			cartItemRepository.save(cartItemData.get());
		} else {
			cartItemRepository.delete(cartItemData.get());
		}
	}

	@Override
	public void removeCart(CommonIdEmailRequestDTO requestDTO) {
		Optional<ProfileEntity> userData = profileRepository.findByEmail(requestDTO.getEmail().trim());
		if(!userData.isPresent()) {
			throw new RuntimeException("User Not Found..");
		}
		
		Optional<CartEntity> cartData = cartRepository.findByProfileId(userData.get().getProfileId());
		if(!cartData.isPresent()) {
			throw new RuntimeException("Cart Not Found");
		}
		
		Optional<ProductEntity> productData = productRepository.findByProductTokan(requestDTO.getProductTokan().trim());
		if(!productData.isPresent()) {
			throw new RuntimeException("Product Data Not Found..");
		}
		
		Optional<CartItemEntity> cartItemData = cartItemRepository.findByCartIdAndProductId(cartData.get().getCartId(), productData.get().getProductId());
		if(!cartItemData.isPresent()) {
			throw new RuntimeException("Cart Item Not Found");
		}
		cartItemRepository.delete(cartItemData.get());
	}
	
	@Override
	public CartResponse getAllCartData(String email, Integer page, Integer size, String sort) {

		Optional<ProfileEntity> userData = profileRepository.findByEmail(email.trim());
		if(!userData.isPresent()) {
			throw new RuntimeException("User Not Found..");
		}
		
		Optional<CartEntity> cartData = cartRepository.findByProfileId(userData.get().getProfileId());
		if(!cartData.isPresent()) {
			throw new RuntimeException("Cart Not Found");
		}
		
	    List<CartItemEntity> cartItems;

	    // ------ PAGINATION LOGIC -------
	    if (page != null && size != null) {

	        Sort sorting = sort.equalsIgnoreCase("asc")
	                ? Sort.by("addedDateTime").ascending()
	                : Sort.by("addedDateTime").descending();

	        Pageable pageable = PageRequest.of(page, size, sorting);

	        Page<CartItemEntity> pagedItems =
	                cartItemRepository.findByCartId(cartData.get().getCartId(), pageable);

	        cartItems = pagedItems.getContent();

	    } else {
	        // No pagination → return all items sorted
	        Sort sorting = sort.equalsIgnoreCase("asc")
	                ? Sort.by("addedDateTime").ascending()
	                : Sort.by("addedDateTime").descending();

	        cartItems = cartItemRepository.findByCartId(cartData.get().getCartId());
	        cartItems.sort((a, b) ->
	                sort.equalsIgnoreCase("asc")
	                        ? a.getAddedDateTime().compareTo(b.getAddedDateTime())
	                        : b.getAddedDateTime().compareTo(a.getAddedDateTime())
	        );
	    }

	    List<CartItemResponse> itemResponses = cartItems.stream()
	            .flatMap(item -> productRepository.findById(item.getProductId())
	                    .map(product -> {

	                        ProductResponse productRes = new ProductResponse();
	                        productRes.setProductId(product.getProductId());
	                        productRes.setProductTokan(product.getProductTokan());
	                        productRes.setProductName(product.getProductName());
	                        productRes.setPrice(product.getPrice());

	                        CartItemResponse itemRes = new CartItemResponse();
	                        itemRes.setCartItemId(item.getCartItemId());
	                        itemRes.setQuantity(item.getQuantity());
	                        itemRes.setAddedDateTime(item.getAddedDateTime());
	                        itemRes.setProduct(productRes);

	                        return itemRes;

	                    })
	                    .stream())   // if product not found → empty stream (skip)
	            .collect(Collectors.toList());

	    // final cart response
	    CartResponse response = new CartResponse();
	    response.setCartId(cartData.get().getCartId());
	    response.setProfileId(userData.get().getProfileId());
	    response.setCartItems(itemResponses);

	    return response;
	}

	@Override
	public CartTotalResponse getCartTotal(String email) {

		Optional<ProfileEntity> userData = profileRepository.findByEmail(email.trim());
		if(!userData.isPresent()) {
			throw new RuntimeException("User Not Found..");
		}
		
		Optional<CartEntity> cartData = cartRepository.findByProfileId(userData.get().getProfileId());
		if(!cartData.isPresent()) {
			throw new RuntimeException("Cart Not Found");
		}
		
	    List<CartItemEntity> items = cartItemRepository.findByCartId(cartData.get().getCartId());

	    long totalPrice = 0;
	    int totalItems = 0;

	    for (CartItemEntity item : items) {
	    	Optional<ProductEntity> productData = productRepository.findById(item.getProductId());
	    	if(!productData.isPresent()) {
	    		continue;
	    	}
	      
	        long lineTotal = productData.get().getPrice() * item.getQuantity();

	        totalPrice += lineTotal;
	        totalItems += item.getQuantity();
	    }

	    CartTotalResponse res = new CartTotalResponse();
	    res.setProfileId(userData.get().getProfileId());
	    res.setTotalItems(totalItems);
	    res.setFinalTotalPrice(totalPrice);

	    return res;
	}
}