package com.home.controller;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.home.dto.ProductDTO;
import com.home.entity.Product;
import com.home.enumm.Avability;
import com.home.service.ProductService;

@RestController
@CrossOrigin(allowCredentials = "true", originPatterns  = "http://localhost:5173",methods = {RequestMethod.DELETE,RequestMethod.PATCH,RequestMethod.GET,RequestMethod.POST
		,RequestMethod.PUT} , exposedHeaders = "*")
public class ProductController
{
	
		@Autowired
		ProductService service;
		@PostMapping("/addproduct")
		@PreAuthorize("hasRole('ADMIN')")
		public ResponseEntity<?> addProduct(@RequestPart("product") Product product,
		        @RequestPart("image") MultipartFile image)
		{
			System.out.println(":kkkkk");
			if(product.getQty()>0)
			{
				System.out.println("OKAY");
				product.setAvailable(Avability.AVAILABLE);
			}
			else 
			{
				product.setAvailable(Avability.NOTAVAILABLE);
			}
			
			 try 
			 {
			        product.setImage(image.getBytes());
			        product.setImgeType(image.getContentType());
			        service.addProducts(product).orElseThrow(()->new  Exception("Failed To ADD Product"));
			 }
			 catch (Exception e)
			 {
			        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
			 }
			return ResponseEntity.ok("Product Added Succesfully");
		}	
		
		@GetMapping("/allproducts")
		@PreAuthorize("hasAnyRole('ADMIN','USER')")
		public ResponseEntity<?> getAllProduccts() 
		{
			Optional<List<ProductDTO>> productDto=service.getAllProducts();
			if(productDto.isEmpty())
			{
				return ResponseEntity.ok("NO PRODUCT WERER ADDED");
			}
			return ResponseEntity.ok(productDto);
			
		}
		
		@GetMapping("/searchbycategory")
		public ResponseEntity<?> searchByCategory(@RequestParam String category)
		{
			
			return ResponseEntity.ok(service.searchBYCategory(category));
			
		}
		
		@GetMapping("/product/{productId}")
		public ResponseEntity<?> getPrdouctByProductId(@PathVariable("productId") Long productId)
		{
			return ResponseEntity.ok(service.getProductById(productId));
		}
		
}
