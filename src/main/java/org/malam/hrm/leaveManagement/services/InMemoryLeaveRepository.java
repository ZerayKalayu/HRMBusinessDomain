package org.malam.hrm.leaveManagement.services;

import org.malam.hrm.employeeManagement.models.Employee;
import org.malam.hrm.leaveManagement.models.Leave;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryLeaveRepository {

    private final Map<Long, Leave> leaveStore = new HashMap<>();

    // Method to save an employee
    public Leave save(Leave leaveRequest) {
        leaveStore.put(leaveRequest.getLeaveId(), leaveRequest);
        return leaveRequest;
    }

    // Method to find an employee by ID
    public Optional<Leave> findById(Long leaveId) {
        return Optional.ofNullable(leaveStore.get(leaveId));
    }

    // Method to check if an employee exists
    public boolean existsById(Long employeeId) {
        return leaveStore.containsKey(employeeId);
    }

    //Method to update the existing employee's record.

    public Leave update(Leave updatedLeave) {
        if (!existsById(updatedLeave.getLeaveId())) {
            throw new RuntimeException("Employee not found");
        }
        leaveStore.put(updatedLeave.getLeaveId(), updatedLeave);
        return updatedLeave;
    }

    // Method to delete an employee by ID
    public void deleteById(Long employeeId) {
        leaveStore.remove(employeeId);
    }



    // Additional methods can be added as needed
}
