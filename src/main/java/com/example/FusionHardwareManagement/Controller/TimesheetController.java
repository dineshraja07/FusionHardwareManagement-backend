package com.example.Timesheet.Controller;

import java.util.List;
import java.util.logging.LoggingMXBean;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Timesheet.models.Record;
import com.example.Timesheet.models.Timesheet;
import com.example.Timesheet.repositories.TimesheetRepository;
import com.example.Timesheet.services.RecordService;
import com.example.Timesheet.services.TimeSheetService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@Slf4j
public class TimesheetController {
	@Autowired
	TimeSheetService timeSheetService;
	@Autowired
	TimesheetRepository timesheetRepository;
    @Autowired
    RecordService recordService;
    
    
	@GetMapping("/timesheet")
	public ResponseEntity<List<Timesheet>> getTimesheet()
	{
		List<Timesheet> list=timeSheetService.getAllTimesheet();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/timesheet/{id}")
	public ResponseEntity<Timesheet> getTimesheet(@PathVariable Long id)
	{
		Timesheet timesheet=timeSheetService.getById(id);
 
		log.info("timesheet is present with the id "+id);
		return ResponseEntity.ok(timesheet);
	}
	
	@GetMapping("/timesheet/{id}/record")
	public ResponseEntity<List<Record>> getRecordsByTimeSheetId(@PathVariable Long id)
	{
		List<Record> list=recordService.getByTimesheetId(id);
		return ResponseEntity.ok(list);
	}
	
	@PostMapping("/timesheet")
	public ResponseEntity<Timesheet> createTimesheet(@RequestBody Timesheet timesheet)
	{
	
          timesheetRepository.save(timesheet);
      	Timesheet timesheet1=timeSheetService.getById(timesheet.getId());
      	 return ResponseEntity.ok(timesheet1) ;  
	}


}
