package com.harsh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harsh.model.Attendance;

public interface AttendenceRepo extends JpaRepository<Attendance, Integer> {

}
