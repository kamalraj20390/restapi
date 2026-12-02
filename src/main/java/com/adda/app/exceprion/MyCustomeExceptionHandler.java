package com.adda.app.exceprion;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.adda.app.bean.MyErrorResponse;
import com.adda.app.exception.ProductNotFoundException;

@RestControllerAdvice
public class MyCustomeExceptionHandler {
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<MyErrorResponse> showCustomErrorMsg(ProductNotFoundException pnf){
		return new ResponseEntity<MyErrorResponse>(
				new MyErrorResponse(new Date().toString(),
						"EXCEPTIOn Occurred",
						500,
						pnf.getMessage()),
				HttpStatus.INTERNAL_SERVER_ERROR
				);
	}

}
