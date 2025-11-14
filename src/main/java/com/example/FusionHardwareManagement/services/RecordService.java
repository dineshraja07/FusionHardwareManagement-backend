package com.example.Timesheet.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Timesheet.models.*;
import com.example.Timesheet.repositories.*;

@Service
public class RecordService {
	@Autowired
	  private  RecordRepository recordRepository;
	  public RecordService()
	  {
		  System.out.println("Record service bean created");
	  }
	  
	  
	  public List<Record> getByTimesheetId(Long id)
	  {
		   List<Record> list=new ArrayList<>();
	          for(Record record:recordRepository.findAll())
	          {
	        	  if(record.getTimesheet().getEmployeeId() ==id)
	        	  {
	        		  list.add(record);
	        	  }
	          }
	           return list;
	           
	  }
	  public Record getById(Long id)
	  {
		  Optional<Record> record=recordRepository.findById(id);
		  return record.get();
		  
	  }
	
}
