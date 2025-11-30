package com.ecommerce.app.controller;

import java.util.List;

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

import com.ecommerce.app.dto.ProductDisableRequestDTO;
import com.ecommerce.app.dto.ProductResponseToSellerDTO;
import com.ecommerce.app.dto.ProductResponseToUserDTO;
import com.ecommerce.app.dto.ProductSaveRequestDTO;
import com.ecommerce.app.dto.ResponseDTO;
import com.ecommerce.app.entity.ProductEntity;
import com.ecommerce.app.serviceI.ProductServiceI;

@RestController
@RequestMapping("/api/product")
@CrossOrigin("*")
public class ProductController {
	
	ResponseDTO response=new ResponseDTO();
	
	@Autowired
	ProductServiceI productServiceI;
	
	@PostMapping("/save")
    public ResponseEntity<?> saveProductData(@RequestBody ProductSaveRequestDTO requestDTO) {
		try {
        	ProductEntity entity = productServiceI.saveProductData(requestDTO);
        	response.setStatusCode(HttpStatus.SC_CREATED);
			response.setMessage("Product Data Added Successfully");
			return ResponseEntity.ok(response);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
    }
	
	@GetMapping("/by-id/get/{productId}")
	public ResponseEntity<?> getProductById(@PathVariable Long productId) {
		try {
        	ProductEntity entity = productServiceI.getProductById(productId);
        	return ResponseEntity.ok(entity);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
	}

	@GetMapping("/by-tokan/get/{productTokan}")
	public ResponseEntity<?> getProductByToken(@PathVariable String productTokan) {
		try {
        	ProductEntity entity = productServiceI.getProductByToken(productTokan);
        	return ResponseEntity.ok(entity);	 
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
	}
	
	@PutMapping("/disable")
	public ResponseEntity<?> disable(@RequestBody ProductDisableRequestDTO requestDTO) {
		try {
			productServiceI.disableProduct(requestDTO);
			response.setStatusCode(HttpStatus.SC_OK);
			response.setMessage("Product Data Updated Successfully..."); 
			return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
	}
	
	@GetMapping("/all-for-seller/get")
	public ResponseEntity<?> getAllProductsForSeller(@RequestParam String email,
	                                           @RequestParam(required = false) Long productId,
	                                           @RequestParam(required = false) String productName,
	                                           @RequestParam(required = false) String productTokan,
	                                           @RequestParam(required = false) Long priceFrom,
	                                           @RequestParam(required = false) Long priceTo,
	                                           @RequestParam(required = false) String dateFrom,
	                                           @RequestParam(required = false) String dateTo,
	                                           @RequestParam(required = false) Integer pageNum,
	                                           @RequestParam(required = false) Integer pageSize,
	                                           @RequestParam(defaultValue = "ASC") String sort) {
		try {
			List<ProductResponseToSellerDTO> responseDTO = productServiceI.getAllProductsForSeller(
		            email, productId, productName, productTokan,
		            priceFrom, priceTo, dateFrom, dateTo, pageNum, pageSize, sort);
			return ResponseEntity.ok(responseDTO);
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
	}
	
	@GetMapping("/all-for-user/get")
	public ResponseEntity<?> getAllProductsForUser(
	                                           @RequestParam(required = false) String productName,
	                                           @RequestParam(required = false) Long priceFrom,
	                                           @RequestParam(required = false) Long priceTo,
	                                           @RequestParam(required = false) Integer pageNum,
	                                           @RequestParam(required = false) Integer pageSize,
	                                           @RequestParam(defaultValue = "ASC") String sort) {
		try {
			List<ProductResponseToUserDTO> responseDTO = productServiceI.getAllProductsForUser(productName, priceFrom, 
					priceTo, pageNum, pageSize, sort);
			return ResponseEntity.ok(responseDTO);
        } catch (RuntimeException e) {
        	response.setStatusCode(HttpStatus.SC_BAD_REQUEST);
			response.setMessage(e.getMessage());
			return ResponseEntity.ok(response);
        }
	}


	
//    @GetMapping("/getAllByEmail")
//    public ResponseEntity<?> getAllByEmail(@RequestParam String email) {
//        return ResponseEntity.ok(productService.getAllByEmail(email));
//    }
//
//    @PutMapping("/update/{id}")
//    public ResponseEntity<?> update(
//            @PathVariable Long id,
//            @RequestBody ProductSaveDto dto) {
//        return ResponseEntity.ok(productService.updateProduct(id, dto));
//    }
//
   
	

}
