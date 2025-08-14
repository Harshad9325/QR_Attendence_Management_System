package com.harsh.service.impl;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harsh.exceptions.ResourceNOtFoundException;
import com.harsh.model.Attendance;
import com.harsh.model.Student;
import com.harsh.repository.AttendenceRepo;
import com.harsh.repository.LeaveRequestRepo;
import com.harsh.repository.StudentRepo;
import com.harsh.service.AttendenceService;

@Service
public class AttendenceServiceImpl implements AttendenceService {

	@Autowired
	private AttendenceRepo attendenceRepo;
	@Autowired
	private StudentRepo repo;
	@Autowired
	private LeaveRequestRepo leaveRequestRepo;

//mark attendance
	@Override
	public Attendance markAttendence(Attendance attendance, int sid) {
		Optional<Student> studentOptional = repo.findById(sid);
		if (studentOptional.isEmpty()) {
			throw new ResourceNOtFoundException("Student", "id", sid);
		}

		Student student = studentOptional.get();

		Attendance attendance2 = new Attendance();
		attendance2.setStudent(student);
		attendance2.setDate(LocalDate.now().toString());
		attendance2.setTime(LocalTime.now().toString());
		attendance2.setStatus(attendance.getStatus());
		return attendenceRepo.save(attendance2);
	}

	@Override
	public Optional<Attendance> getAttendenceById(int id) {
		return attendenceRepo.findById(id);

	}

	@Override
	public List<Attendance> getAllAttendence() {
		return attendenceRepo.findAll();

	}

	@Override
	public Optional<Attendance> updateAttendence(Attendance attendance, int id) {
		Attendance attendance2 = attendenceRepo.findById(id)
				.orElseThrow(() -> new ResourceNOtFoundException("Attendence", "id", id));
		attendance2.setDate(LocalDate.now().toString());
		attendance2.setTime(LocalTime.now().toString());
		attendance2.setStatus(attendance.getStatus());
		Attendance save = attendenceRepo.save(attendance2);
		return Optional.of(save);
	}

	@Override
	public void deleteAttendence(int id) {
	attendenceRepo.deleteById(id);	
	}
}
