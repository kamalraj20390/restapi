package com.adda.app.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductPatchDto {
	private String name;
	private BigDecimal price;
	private Integer quantity;
}
