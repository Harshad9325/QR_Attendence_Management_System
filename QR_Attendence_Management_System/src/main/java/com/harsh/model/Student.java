package com.harsh.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int sid;

	private String name;

	private String rollNumber;

	private String email;

	private String qrCodeUrl;

	// One student can have many attendance records
	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL,orphanRemoval = true)
	@JsonIgnore
	private List<Attendance> attendanceList;
	
	// One student can have many leave records
		@OneToMany(mappedBy = "student", cascade = CascadeType.ALL,orphanRemoval = true)
		@JsonIgnore
		private List<LeaveRequest> leaveReqList;

}
