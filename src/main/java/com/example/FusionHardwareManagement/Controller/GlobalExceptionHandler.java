package com.example.Timesheet.Controller;

import java.time.LocalDateTime;
import java.util.concurrent.TimeoutException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.Timesheet.Exception.ErrorRespond;
import com.example.Timesheet.Exception.TimesheetException;

import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
   
	@ExceptionHandler(TimesheetException.class)

	public ResponseEntity<?> handleTimesheetNotFoundException(TimesheetException exception)
	{
		log.error(exception.getMessage());
	    ErrorRespond errorRespond=new ErrorRespond(LocalDateTime.now(),exception.getMessage(), "TimesheetNotFoundException");
	   
       return new ResponseEntity<>(errorRespond,HttpStatus.NOT_FOUND);
	}
}
