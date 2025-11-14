package com.example.Timesheet.models;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Record {
    @Id
    private Long id;
    private String date;
    private String workingMode ;
    private String attendence ;
    
    @ManyToOne
    @JoinColumn(name="timesheet_id", nullable=false)
    @JsonBackReference
    private Timesheet timesheet;
    
   
}