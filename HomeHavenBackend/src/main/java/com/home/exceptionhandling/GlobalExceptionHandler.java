package com.home.exceptionhandling;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler
{
	@ExceptionHandler(UserAlreadyExisted.class)
	public ResponseEntity<String> handleUserAlreadyExistedException(UserAlreadyExisted ex)
	{
		return new ResponseEntity<String>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<?> handleDataIntegrityViolation(DataIntegrityViolationException ex)
	{
	       return  new ResponseEntity<String>("User Already Present", HttpStatus.CONFLICT);
	}
	@ExceptionHandler(SQLIntegrityConstraintViolationException.class)
	public ResponseEntity<String> handleConstraintViolation(SQLIntegrityConstraintViolationException ex) 
	{
	        return new  ResponseEntity<String>("User Already Present", HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(SQLException.class)
	public ResponseEntity<String> handleGlobalSqlException(SQLException ex)
	{
		return new ResponseEntity<String>("Unknown Error", HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	@ExceptionHandler(AddressAlreadyPresent.class)
	public ResponseEntity<?> handleAddressAlreadyPresentException()
	{
		return new ResponseEntity<String>("Address Already Present",HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleAllTypeOfException(Exception ex)
	{
		return new ResponseEntity<String>("", HttpStatus.BAD_REQUEST);
	}
	
	
	
}
