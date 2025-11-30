package com.ecommerce.app.serviceimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import com.ecommerce.app.dto.OrderFilterRequest;
import com.ecommerce.app.dto.OrderItemResponseDTO;
import com.ecommerce.app.dto.OrderPlaceDTO;
import com.ecommerce.app.dto.OrderResponseDTO;
import com.ecommerce.app.dto.ProductResponse;
import com.ecommerce.app.dto.ProductResponseDTO;
import com.ecommerce.app.entity.CartEntity;
import com.ecommerce.app.entity.CartItemEntity;
import com.ecommerce.app.entity.OrderEntity;
import com.ecommerce.app.entity.OrderItemEntity;
import com.ecommerce.app.entity.ProductEntity;
import com.ecommerce.app.entity.ProfileEntity;
import com.ecommerce.app.repository.CartItemRepository;
import com.ecommerce.app.repository.CartRepository;
import com.ecommerce.app.repository.OrderItemRepository;
import com.ecommerce.app.repository.OrderRepository;
import com.ecommerce.app.repository.ProductRepository;
import com.ecommerce.app.repository.ProfileRepository;
import com.ecommerce.app.serviceI.OrderServiceI;
import com.ecommerce.app.utility.OrderHelper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class OrderServiceImpl implements OrderServiceI {
	
	@Autowired
	ProfileRepository profileRepository;
	
	@Autowired
	CartRepository cartRepository;
	
	@Autowired
	CartItemRepository cartItemRepository;
	
	@Autowired
	OrderRepository orderRepository;
	
	@Autowired
	OrderItemRepository orderItemRepository;
	
	@Autowired
	ProductRepository productRepository;
	
	@Autowired
	OrderHelper orderHelper;

	@Override
	public void placeOrder(OrderPlaceDTO requestDTO) {
		Optional<ProfileEntity> userData = profileRepository.findByEmail(requestDTO.getEmail().trim());
		if(!userData.isPresent()) {
			throw new RuntimeException("User Data Not Found..");
		}
		
		Optional<CartEntity> cartData = cartRepository.findByProfileId(userData.get().getProfileId());
		if(!cartData.isPresent()) {
			throw new RuntimeException("Cart not found");
		}
		
	    List<CartItemEntity> cartItems;

	    if (requestDTO.getCartItemIds() == null || requestDTO.getCartItemIds().isEmpty()) {
	        cartItems = cartItemRepository.findByCartId(cartData.get().getCartId());
	    } else {
	        cartItems = cartItemRepository.findAllById(requestDTO.getCartItemIds());
	    }

	    if (cartItems.isEmpty()) {
	        throw new RuntimeException("No cart items selected for order");
	    }

	    // CREATE ORDER
	    OrderEntity order = new OrderEntity();
	    order.setProfileId(userData.get().getProfileId());
	    order.setOrderDate(LocalDateTime.now());
	    order.setStatus("PLACED");
	    order = orderRepository.save(order);
	    
	    long totalPrice = 0;

	    for (CartItemEntity cartItem : cartItems) {
	    	Optional<ProductEntity> productData = productRepository.findById(cartItem.getProductId());
	    	if(!productData.isPresent()) {
	    		throw new RuntimeException("Product not found");
	    	}

	        // STOCK CHECK
	        if (productData.get().getStock() < cartItem.getQuantity()) {
	            throw new RuntimeException("Insufficient stock for: " + productData.get().getProductName());
	        }
	        
	        long sumTotal = productData.get().getPrice() * cartItem.getQuantity();
	        totalPrice += sumTotal;
	       
	        // UPDATE STOCK
	        productData.get().setStock(productData.get().getStock() - cartItem.getQuantity());
	        productData.get().setIsOutOfStock(productData.get().getStock() == 0);
	        productRepository.save(productData.get());

	        // CREATE ORDER ITEM
	        OrderItemEntity item = new OrderItemEntity();
	        item.setOrderId(order.getOrderId());
	        item.setProductId(productData.get().getProductId());
	        item.setQuantity(cartItem.getQuantity());
	        item.setPerPiecePrice(productData.get().getPrice());
	        item.setTotalPrice(sumTotal);
	        item.setProductTokan(productData.get().getProductTokan());
	        orderItemRepository.save(item);

	        // REMOVE FROM CART
	        cartItemRepository.delete(cartItem);
	    }
	    order.setTotalOrderPrice(totalPrice);
	    orderRepository.save(order);		
	}

	@Override
	public void cancelOrder(Long orderId) {
		Optional<OrderEntity> orderData = orderRepository.findById(orderId);
		if(!orderData.isPresent()) {
			throw new RuntimeException("Order not found");
		}
		
	    if (orderData.get().getStatus().equalsIgnoreCase("CANCELLED")) {
	    	throw new RuntimeException("Order already cancelled");
	    }

	    List<OrderItemEntity> items = orderItemRepository.findAllByOrderId(orderData.get().getOrderId());

	    for (OrderItemEntity item : items) {
	    	Optional<ProductEntity> productData = productRepository.findById(item.getProductId());
	    	if(!productData.isPresent()) {
	    		continue;
	    	}
	    	
	        // RESTORE STOCK
	    	productData.get().setStock(productData.get().getStock() + item.getQuantity());
	    	productData.get().setIsOutOfStock(false);
	        productRepository.save(productData.get());
	    }

	    orderData.get().setStatus("CANCELLED");
	    orderRepository.save(orderData.get());	
	}

	@Override
	public List<OrderResponseDTO> getAllOrdersHistory(OrderFilterRequest req) throws Exception{

	    ProfileEntity user = profileRepository.findByEmail(req.getEmail())
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    Specification<OrderEntity> spec = orderHelper.filter(req)
	            .and((root, q, cb) -> cb.equal(root.get("profileId"), user.getProfileId()));

	    Pageable pageable = orderHelper.getPageable(req);
	    List<OrderEntity> orders;
	    
	    Sort sort = Sort.by(Sort.Direction.DESC, "orderId");

	    if (pageable != null && pageable.isPaged()) {

	        Pageable sortedPageable = PageRequest.of(
	                pageable.getPageNumber(),
	                pageable.getPageSize(),
	                sort
	        );

	        Page<OrderEntity> pageResult = orderRepository.findAll(spec, sortedPageable);
	        orders = pageResult.getContent();

	    } else {
	        // unpaged case → full sorted list
	        orders = orderRepository.findAll(spec, sort);
	    }

	    List<OrderResponseDTO> responses = new ArrayList<>();

	    for (OrderEntity order : orders) {

	        Specification<OrderItemEntity> itemSpec =
	        		orderHelper.itemFilter(req)
	                        .and((root, q, cb) -> cb.equal(root.get("orderId"), order.getOrderId()));

	        List<OrderItemEntity> orderItems = orderItemRepository.findAll(itemSpec);

	        // If item filtering applied and no items match → skip
	        if (orderItems.isEmpty() && (
	                req.getOrderItemId() != null ||
	                        req.getProductName() != null)) {
	            continue;
	        }

	        // Map each item → DTO
	        List<OrderItemResponseDTO> itemResponses = new ArrayList<>();

	        for (OrderItemEntity item : orderItems) {

	            ProductEntity product = productRepository.findById(item.getProductId()).get();

	            ProductResponseDTO pr = new ProductResponseDTO();
	            pr.setProductName(product.getProductName());
	            pr.setPrice(product.getPrice());

	            OrderItemResponseDTO ir = new OrderItemResponseDTO();
	            ir.setOrderItemId(item.getOrderItemId());
	            ir.setQuantity(item.getQuantity());
	            ir.setPerPiecePrice(item.getPerPiecePrice());
	            ir.setTotalPrice(item.getTotalPrice());
	            ir.setProduct(pr);

	            itemResponses.add(ir);
	        }

	        // Set final order response
	        OrderResponseDTO or = new OrderResponseDTO();
	        or.setOrderId(order.getOrderId());
	        or.setOrderDate(order.getOrderDate());
	        or.setStatus(order.getStatus());
	        or.setTotalPrice(order.getTotalOrderPrice());
	        or.setItems(itemResponses);

	        responses.add(or);
	    }

	    return responses;
	}

	@Override
	public Object getAllOrdersHistoryToSeller(OrderFilterRequest req) {

	    // 1) Validate user
	    ProfileEntity user = profileRepository.findByEmail(req.getEmail())
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    Long sellerId = user.getProfileId();

	    // 2) Find seller products
	    List<ProductEntity> productList = productRepository.findAllBySellerId(sellerId);

	    List<Long> sellerProductIds = productList.stream()
	            .map(ProductEntity::getProductId)
	            .collect(Collectors.toList());

	    if (sellerProductIds.isEmpty()) {
	        return Collections.emptyList();
	    }

	    // 3) Find all order items related to seller's products
	    List<OrderItemEntity> orderItemList =
	            orderItemRepository.findAllByProductIdIn(sellerProductIds);

	    List<Long> orderIds = orderItemList.stream()
	            .map(OrderItemEntity::getOrderId)
	            .distinct()
	            .collect(Collectors.toList());

	    if (orderIds.isEmpty()) {
	        return Collections.emptyList();
	    }

	    // 4) Build order spec
	    Specification<OrderEntity> spec = orderHelper.filter(req)
	            .and((root, q, cb) -> root.get("orderId").in(orderIds));

	    // 5) Apply pagination + forced sorting
	    Pageable pageable = orderHelper.getPageable(req);
	    Sort sort = Sort.by(Sort.Direction.DESC, "orderId");

	    List<OrderEntity> orders;

	    if (pageable != null && pageable.isPaged()) {
	        Pageable sortedPageable = PageRequest.of(
	                pageable.getPageNumber(),
	                pageable.getPageSize(),
	                sort
	        );
	        Page<OrderEntity> pageResult = orderRepository.findAll(spec, sortedPageable);
	        orders = pageResult.getContent();
	    } else {
	        orders = orderRepository.findAll(spec, sort);
	    }

	    // 6) Build response
	    List<OrderResponseDTO> responses = new ArrayList<>();

	    for (OrderEntity order : orders) {

	        // Filter items for this order + apply item-level filters
	        Specification<OrderItemEntity> itemSpec = orderHelper.itemFilter(req)
	                .and((root, q, cb) -> cb.equal(root.get("orderId"), order.getOrderId()));

	        // fetch all items that match filters
	        List<OrderItemEntity> allItems = orderItemRepository.findAll(itemSpec);

	        // keep only seller items
	        List<OrderItemEntity> orderItems = allItems.stream()
	                .filter(i -> sellerProductIds.contains(i.getProductId()))
	                .collect(Collectors.toList());

	        // If seller has no items in this order → SKIP it
	        if (orderItems.isEmpty()) {
	            continue;
	        }

	        // Convert items to DTO
	        List<OrderItemResponseDTO> itemResponses = new ArrayList<>();

	        for (OrderItemEntity item : orderItems) {

	            ProductEntity product = productRepository.findById(item.getProductId()).get();

	            ProductResponse pr = new ProductResponse();
	            pr.setProductId(product.getProductId());
	            pr.setProductName(product.getProductName());
	            pr.setPrice(product.getPrice());
	            pr.setProductTokan(product.getProductTokan());

	            OrderItemResponseDTO ir = new OrderItemResponseDTO();
	            ir.setOrderItemId(item.getOrderItemId());
	            ir.setQuantity(item.getQuantity());
	            ir.setPerPiecePrice(item.getPerPiecePrice());
	            ir.setTotalPrice(item.getTotalPrice());
	            ir.setProduct(pr);

	            itemResponses.add(ir);
	        }

	        // Build full order response
	        OrderResponseDTO or = new OrderResponseDTO();
	        or.setOrderId(order.getOrderId());
	        or.setOrderDate(order.getOrderDate());
	        or.setStatus(order.getStatus());
	        or.setTotalPrice(order.getTotalOrderPrice());
	        or.setItems(itemResponses);

	        responses.add(or);
	    }

	    return responses;
	}

}