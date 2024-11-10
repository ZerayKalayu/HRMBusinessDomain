package org.malam.hrm.leaveManagement.services;



import org.malam.hrm.employeeManagement.models.Employee;
import org.malam.hrm.leaveManagement.models.Leave;
import org.malam.hrm.leaveManagement.models.LeaveStatus;
import org.malam.hrm.leaveManagement.models.LeaveType;

import java.time.LocalDate;
import java.util.*;

public class LeaveService {
    //private final Map<Long, Leave> leaveRepository = new HashMap<>();
    private InMemoryLeaveRepository leaveRepository = new InMemoryLeaveRepository();
    private List<Leave> leaveRequests = new ArrayList<>();
    private int nextLeaveId = 1;

    private long currentLeaveId = 1;

    public LeaveService() {
        this.leaveRequests = new ArrayList<>(); // Initialize the employee list;
    }
    public LeaveService(InMemoryLeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }

    public Leave submitLeaveRequest(Leave leaveRequest) throws IllegalAccessException {

        // Ensure the employee details are not empty
        if (leaveRequest == null) {
            throw new IllegalArgumentException("Leave details cannot be empty");
        }

        //Throw an exception if the user tries to add the employee twice.
        if (leaveRepository.existsById(leaveRequest.getLeaveId())) {
            throw new IllegalAccessException("Employee with ID " + leaveRequest.getLeaveId() + " already exists.");
        }
        // Calculate leave days
        leaveRequest.calculateLeaveDays();

        return leaveRepository.save(leaveRequest);

    }

    /*public Leave submitLeaveRequest(Employee employee,
                            LeaveType leaveType,
                            LocalDate fromDate,
                            LocalDate thruDate) {
        Leave leave = Leave.builder()
                .leaveId(currentLeaveId++)
                .employee(employee)
                .leaveType(leaveType)
                .fromDate(fromDate)
                .thruDate(thruDate)
                .status(LeaveStatus.PENDING) // Set status to PENDING initially
                .build();

        leave.calculateLeaveDays(); // Calculate leave days
        return leaveRepository.save(leave);
        //leaveRepository.put(leave.getLeaveId(), leave); // Store the leave request
        //return leave;
    }*/

    public Optional<Leave> getLeave(Long leaveId) {
        return leaveRepository.findById(leaveId);
    }

    // CREATE: Add a new leave
    public Leave createLeave(Employee employee,
                             LeaveType leaveType,
                             LocalDate startDate,
                             LocalDate endDate,
                             int leaveDays,
                             LeaveStatus status) {
        Leave leave = new Leave((long) nextLeaveId++,
                               employee,
                               leaveType,
                               startDate,
                               endDate,
                               leaveDays,
                               LeaveStatus.PENDING,"");
        leaveRequests.add(leave);
        return leave;
    }

    // READ: View a specific leave by its ID
    public Optional<Leave> getLeaveById(Long leaveId) {
        return leaveRequests.stream()
                .filter(leave -> leave.getLeaveId() == leaveId)
                .findFirst();
    }

    // READ: View all leaves for a specific employee
    public List<Leave> getLeavesByEmployeeId(int employeeId) {
        return leaveRequests.stream()
                .filter(leave -> leave.getEmployee().getEmployeeId() == employeeId)
                .toList();
    }

    // UPDATE: Update an existing leave
    public Leave updateLeave(Long leaveId,
                             LocalDate newStartDate,
                             LocalDate newEndDate,
                             LeaveType newLeaveType,
                             LeaveStatus newStatus) {
        Optional<Leave> leaveOpt = getLeaveById(leaveId);
        if (leaveOpt.isPresent()) {
            Leave leave = leaveOpt.get();
            leave.setFromDate(newStartDate);
            leave.setThruDate(newEndDate);
            leave.setLeaveType(newLeaveType);
            leave.setStatus(newStatus);
            return leave;
        } else {
            throw new IllegalArgumentException("Leave with ID " + leaveId + " not found.");
        }
    }

    // Review Leave Request
    public void reviewLeaveRequest(Long leaveId, boolean approve) throws IllegalArgumentException {
        Optional<Leave> leave = leaveRepository.findById(leaveId);
        if (leave == null) {
            throw new IllegalArgumentException("Leave request not found.");
        }
        leave.get().setStatus(approve ? LeaveStatus.APPROVED : LeaveStatus.REJECTED);
    }

    // DELETE: Delete a leave by its ID
    public boolean deleteLeave(int leaveId) {
        return leaveRequests.removeIf(leave -> leave.getLeaveId() == leaveId);
    }

}
