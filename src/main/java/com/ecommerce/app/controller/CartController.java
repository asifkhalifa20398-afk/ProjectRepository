package com.ecommerce.app.controller;

import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ecommerce.app.dto.CommonIdEmailRequestDTO;
import com.ecommerce.app.dto.ProductAddToCartDTO;
import com.ecommerce.app.dto.ResponseDTO;
import com.ecommerce.app.serviceI.CartServiceI;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin("*")
public class CartController {
	
	@Autowired
	CartServiceI cartServiceI;
	
	ResponseDTO response = new ResponseDTO();
	
	@PostMapping("/add")
    public ResponseEntity<?> productAddToCart(@RequestBody ProductAddToCartDTO requestDto) {
		try {
			cartServiceI.productAddToCart(requestDto);
        	response.setStatusCode(HttpStatus.SC_CREATED);
			response.setMessage("Product Added In Cart Successfully..");
			return ResponseEntity.ok(response);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
    }
	
	@PutMapping("/item-quantity/increase")
    public ResponseEntity<?> itemQuantityIncrease(@RequestBody CommonIdEmailRequestDTO requestDTO) {
		try {
			cartServiceI.itemQuantityIncrease(requestDTO);
        	response.setStatusCode(HttpStatus.SC_CREATED);
			response.setMessage("Item Qunatity Increases Successfully...");
			return ResponseEntity.ok(response);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
    }

    @PutMapping("/item-quantity/decrease")
    public ResponseEntity<?> itemQuantityDecrease(@RequestBody CommonIdEmailRequestDTO requestDTO) {
		try {
			cartServiceI.itemQuantityDecrease(requestDTO);
        	response.setStatusCode(HttpStatus.SC_CREATED);
			response.setMessage("Item Qunatity Decreases Successfully...");
			return ResponseEntity.ok(response);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
    }

    @DeleteMapping("/remove")
    public ResponseEntity<?> removeCart(@RequestBody CommonIdEmailRequestDTO requestDTO) {
    	try {
			cartServiceI.removeCart(requestDTO);
        	response.setStatusCode(HttpStatus.SC_CREATED);
			response.setMessage("Cart Removed Successfully...");
			return ResponseEntity.ok(response);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
    }
    
    @GetMapping("/all-data/get")
    public ResponseEntity<?> getAllCartData(@RequestParam String email,@RequestParam(required = false) Integer page,
            						 @RequestParam(required = false) Integer size,@RequestParam(defaultValue = "desc") String sort) {
    	try {
    		return ResponseEntity.ok(cartServiceI.getAllCartData(email, page, size, sort)); 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
    }

    @GetMapping("/total/get")
    public ResponseEntity<?> getCartTotal(@RequestParam String email) {
    	try {
    		return ResponseEntity.ok(cartServiceI.getCartTotal(email));
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }      
    }

	
}
