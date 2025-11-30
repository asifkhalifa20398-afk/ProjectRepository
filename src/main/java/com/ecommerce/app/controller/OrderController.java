package com.ecommerce.app.controller;

import java.time.LocalDate;

import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.app.dto.OrderFilterRequest;
import com.ecommerce.app.dto.OrderPlaceDTO;
import com.ecommerce.app.dto.ResponseDTO;
import com.ecommerce.app.entity.OrderEntity;
import com.ecommerce.app.entity.ProductEntity;
import com.ecommerce.app.serviceI.OrderServiceI;

@RestController
@RequestMapping("/api/order")
@CrossOrigin("*")
public class OrderController {

	ResponseDTO response = new ResponseDTO();
	
	@Autowired
	OrderServiceI orderServiceI;
	
	@PostMapping("/place")
	public ResponseEntity<?> placeOrder(@RequestBody OrderPlaceDTO requestDTO) {
		try {
        	orderServiceI.placeOrder(requestDTO);
        	response.setStatusCode(HttpStatus.SC_CREATED);
			response.setMessage("Order Placed Successfully");
			return ResponseEntity.ok(response);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
	}

	@PutMapping("/cancel/{orderId}")
	public ResponseEntity<?> cancelOrder(@PathVariable Long orderId) {
		try {
        	orderServiceI.cancelOrder(orderId);
        	response.setStatusCode(HttpStatus.SC_CREATED);
			response.setMessage("Order Cancelled Successfully");
			return ResponseEntity.ok(response);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
	}
	
	@GetMapping("/all-history-to-user/get")
	public ResponseEntity<?> getAllOrdersHistory(@RequestParam String email,
	        @RequestParam(required = false) Long orderId,
	        @RequestParam(required = false) Long orderItemId,
	        @RequestParam(required = false) String productName,
	        @RequestParam(required = false) String status,
	        @RequestParam(required = false) String fromDate,
	        @RequestParam(required = false) String toDate,
	        @RequestParam(required = false) Integer pageNum,
	        @RequestParam(required = false) Integer pageSize,
	        @RequestParam(required = false) String sortField,
	        @RequestParam(required = false) String sortDir
	) throws Exception {
		try {
			OrderFilterRequest req = new OrderFilterRequest();
		    req.setEmail(email);
		    req.setOrderId(orderId);
		    req.setOrderItemId(orderItemId);
		    req.setProductName(productName);
		    req.setStatus(status);
		    req.setPage(pageNum);
		    req.setSize(pageSize);
		    req.setSortField(sortField);
		    req.setSortDir(sortDir);

		    if (fromDate != null) req.setDateFrom(LocalDate.parse(fromDate));
		    if (toDate != null) req.setDateTo(LocalDate.parse(toDate));

		    return ResponseEntity.ok(orderServiceI.getAllOrdersHistory(req));
		} catch (Exception e) {
			response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
		}
	}
	
	@GetMapping("/all-history-to-seller/get")
	public ResponseEntity<?> getAllOrdersHistoryToSeller(@RequestParam String email,
			@RequestParam(required = false) Long orderId,
	        @RequestParam(required = false) Long orderItemId,
	        @RequestParam(required = false) String productName,
	        @RequestParam(required = false) String status,
	        @RequestParam(required = false) String fromDate,
	        @RequestParam(required = false) String toDate,
	        @RequestParam(required = false) Integer pageNum,
	        @RequestParam(required = false) Integer pageSize,
	        @RequestParam(required = false) String sortField,
	        @RequestParam(required = false) String sortDir,
	        @RequestParam(required = false) String productTokan
	) throws Exception {
		try {
			OrderFilterRequest req = new OrderFilterRequest();
		    req.setEmail(email);
		    req.setOrderId(orderId);
		    req.setOrderItemId(orderItemId);
		    req.setProductName(productName);
		    req.setStatus(status);
		    req.setPage(pageNum);
		    req.setSize(pageSize);
		    req.setSortField(sortField);
		    req.setSortDir(sortDir);
		    req.setProductTokan(productTokan);
		    if (fromDate != null) req.setDateFrom(LocalDate.parse(fromDate));
		    if (toDate != null) req.setDateTo(LocalDate.parse(toDate));

		    return ResponseEntity.ok(orderServiceI.getAllOrdersHistoryToSeller(req));
		} catch (Exception e) {
			response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
		}
	}
}
