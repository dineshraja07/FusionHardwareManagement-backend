package com.example.Timesheet.models;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Timesheet {
    @Id
    private Long id;
    private Long employeeId;
    @OneToMany(mappedBy="timesheet")
    @JsonManagedReference
    private List<Record> records;
}