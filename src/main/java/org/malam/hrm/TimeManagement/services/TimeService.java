package org.malam.hrm.TimeManagement.services;

import org.malam.hrm.TimeManagement.Models.Time;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TimeService {
    private Map<Long, List<Time>> employeeTimeRecords = new HashMap<>();

    public void recordTimeEntry(Long employeeId, Time timeEntry) {
        employeeTimeRecords.computeIfAbsent(employeeId, k -> new ArrayList<>()).add(timeEntry);
    }

    public List<Time> getEmployeeTimeRecords(Long employeeId) {
        return employeeTimeRecords.getOrDefault(employeeId, new ArrayList<>());
    }
}
