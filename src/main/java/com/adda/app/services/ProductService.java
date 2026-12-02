package com.adda.app.services;

import java.util.List;

import com.adda.app.dto.ProductPatchDto;
import com.adda.app.dto.ProductRequestDto;
import com.adda.app.dto.ProductResponseDto;

public interface ProductService {
	ProductResponseDto create(ProductRequestDto dto);
	List<ProductResponseDto> getAll();
	ProductResponseDto getById(Long id);
	ProductResponseDto update(Long id,ProductRequestDto dto);
	ProductResponseDto patch(Long id,ProductPatchDto dto);
	void delete(Long id);

}
