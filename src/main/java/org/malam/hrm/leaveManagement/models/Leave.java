package org.malam.hrm.leaveManagement.models;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.malam.hrm.employeeManagement.models.Employee;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Leave {
    private Long leaveId;
    private Employee employee; // Employee ID who is requesting leave
    private LeaveType leaveType;
    private LocalDate fromDate;
    private LocalDate thruDate;
    private int leaveDays;
    private LeaveStatus status;
    private String reasonOfRejection;

    public void calculateLeaveDays() {
        this.leaveDays = (int) (thruDate.toEpochDay() - fromDate.toEpochDay() + 1);
    }
}