package com.example.Timesheet.services;

import java.util.List;
import com.example.Timesheet.Exception.TimesheetException;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Timesheet.models.*;
import com.example.Timesheet.repositories.*;

@Service
public class TimeSheetService {
	@Autowired
	  private  TimesheetRepository timesheetRepository;
	
	  public List<Timesheet> getAllTimesheet()
	  {
		    List<Timesheet> list=timesheetRepository.findAll();
		    return list;
	  }
	  public Timesheet getById(Long id)
	  {
		  Timesheet timesheet=timesheetRepository.findById(id).orElseThrow(()->new TimesheetException("Time sheet Not found with the id "+id));
		  return timesheet;
	  }
}
