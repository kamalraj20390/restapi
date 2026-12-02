package com.adda.app.dto;

import java.math.BigDecimal;

import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDto {
	@NotEmpty(message = "name not blank")
	private String name;
	private BigDecimal price;
	private Integer quantity;
}
