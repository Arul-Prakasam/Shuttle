package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Attendance;

public interface AttendanceService {

  Attendance saveAttendance(Attendance attendance);

  List<Attendance> getAllAttendances();

  Attendance getAttendanceById(Long id);

  Attendance updateAttendance(Long id, Attendance attendance);

  void deleteAttendance(Long id);
}

