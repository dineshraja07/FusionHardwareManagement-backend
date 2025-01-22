package com.example.Timesheet.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.example.Timesheet.models.Record;

import com.example.Timesheet.services.RecordService;

@RestController
@RequestMapping("/api")
public class RecordController {
	@Autowired
	RecordService recordService;

	@GetMapping("/record/{id}")
	public ResponseEntity<Record> getTimesheet(@PathVariable Long id) {
		Record record = recordService.getById(id);
		return ResponseEntity.ok(record);
	}

}
