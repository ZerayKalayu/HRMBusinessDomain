package org.malam.hrm.AttendanceManagement.services;

import org.malam.hrm.AttendanceManagement.models.Attendance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AttendanceService {
    private final Map<Long, List<Attendance>> employeeAttendanceRecords = new HashMap<>();

    public void recordAttendance(Long employeeId, Attendance attendance) {
         employeeAttendanceRecords.computeIfAbsent(employeeId, k -> new ArrayList<>()).add(attendance);
    }

    public List<Attendance> getEmployeeAttendanceRecords(Long employeeId) {
        return employeeAttendanceRecords.getOrDefault(employeeId, new ArrayList<>());
    }
}
