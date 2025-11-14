package com.example.Timesheet.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Timesheet.models.*;
@Repository
public interface TimesheetRepository extends JpaRepository<Timesheet, Long> {
	  
}
