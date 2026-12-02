package com.adda.app.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.adda.app.dto.ProductPatchDto;
import com.adda.app.dto.ProductRequestDto;
import com.adda.app.dto.ProductResponseDto;
import com.adda.app.entity.Product;
import com.adda.app.repository.ProductRepository;
import com.adda.app.services.ProductService;

import jakarta.transaction.Transactional;
@Service
public class ProductServiceImpl implements ProductService{
	@Autowired
	private ProductRepository repository;
	
	ProductResponseDto toDto(Product product) {
		return new ProductResponseDto(
				product.getId(),
				product.getName(),
				product.getPrice(),
				product.getQuantity()
				);
	}
	@Override
	public ProductResponseDto create(ProductRequestDto dto) {
		Product product=new Product(
				dto.getName(), 
				dto.getPrice(), 
				dto.getQuantity()
				);
		return toDto(repository.save(product));
	}

	@Override
	public List<ProductResponseDto> getAll() {
		return repository.findAll().stream().map(this::toDto).toList();
	}

	@Override
	@Cacheable("getId")
	public ProductResponseDto getById(Long id) {
		Product product=repository.findById(id).orElseThrow(
				()->new ResponseStatusException(
						HttpStatus.NOT_FOUND, 
						"Product not found with id "+id
						)
				);
		return toDto(product);
	}

	@Override
	@Transactional
	public ProductResponseDto update(Long id, ProductRequestDto dto) {
		Product product=repository.findById(id).orElseThrow(
				()->new ResponseStatusException(
						HttpStatus.NOT_FOUND, 
						"Product not found with id "+id
						)
				);
		product.setName(dto.getName());
		product.setPrice(dto.getPrice());
		product.setQuantity(dto.getQuantity());
		
		return toDto(repository.save(product));
	}

	@Override
	public ProductResponseDto patch(Long id, ProductPatchDto dto) {
		Product product=repository.findById(id).orElseThrow(
				()->new ResponseStatusException(
						HttpStatus.NOT_FOUND, 
						"Product not found with id "+id
						)
				);
		product.setName(dto.getName());
		product.setPrice(dto.getPrice());
		product.setQuantity(dto.getQuantity());
		
		return toDto(repository.save(product));
	}

	@Override
	public void delete(Long id) {
		if(!repository.existsById(id)) {
			throw new ResponseStatusException(
					HttpStatus.NOT_FOUND, 
					"Product not found with id "+id
					);
		}
		repository.deleteById(id);
	}

}
