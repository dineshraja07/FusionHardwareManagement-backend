package com.example.Timesheet.config;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.Timesheet.models.Record;
import com.example.Timesheet.models.Timesheet;
import com.example.Timesheet.repositories.RecordRepository;
import com.example.Timesheet.repositories.TimesheetRepository;
import com.fasterxml.jackson.databind.annotation.JsonAppend.Attr;
@Component
public class SeedData implements CommandLineRunner{
  @Autowired
 TimesheetRepository timesheetRepository;
  @Autowired
  RecordRepository recordRepository;

@Override
public void run(String... args) throws Exception {
   Timesheet timesheet1=new Timesheet();
   timesheet1.setId(1l);
   timesheet1.setEmployeeId(1l);
   timesheetRepository.save(timesheet1);
   Record record1=new Record();
   record1.setAttendence("present");
   record1.setDate(LocalDateTime.now().toString());   
   record1.setTimesheet(timesheet1);
   record1.setId(1l);
   record1.setWorkingMode("office");

   recordRepository.save(record1);

} 

	}
    
	



