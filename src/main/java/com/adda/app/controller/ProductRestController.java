package com.adda.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.adda.app.dto.ProductPatchDto;
import com.adda.app.dto.ProductRequestDto;
import com.adda.app.dto.ProductResponseDto;
import com.adda.app.exception.ProductNotFoundException;
import com.adda.app.services.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {
	@Autowired
	private ProductService service;
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProductResponseDto create(@RequestBody @Valid ProductRequestDto dto) {
		return service.create(dto);
	}
	@GetMapping
	public List<ProductResponseDto> getAll(){
		return service.getAll();
	}
	
	@GetMapping("/{id}")
	public ProductResponseDto getById(@PathVariable("id") Long id) {
		return service.getById(id);
	}
	@PutMapping("/{id}")
	public ProductResponseDto update(
			@PathVariable("id") Long id,
			@RequestBody ProductRequestDto dto) {
		return service.update(id, dto);
	}
	@PatchMapping("/{id}")
	public ProductResponseDto patch(
			@PathVariable("id") Long id,
			@RequestBody ProductPatchDto dto) {
		return service.patch(id, dto);
	}
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable("id") Long id) {
		service.delete(id);
	}
	@GetMapping("/one/{id}")
	public ResponseEntity<String> getProductById(
			@PathVariable("id") Long id
			){
		if(id==150) {
			return new ResponseEntity<>("Product Exist",HttpStatus.OK);
		}else {
			throw new ProductNotFoundException("Product Not Found " +id);
		}
	}
	
}
