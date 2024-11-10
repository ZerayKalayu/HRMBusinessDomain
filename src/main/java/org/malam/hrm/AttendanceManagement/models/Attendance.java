package org.malam.hrm.AttendanceManagement.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.malam.hrm.leaveManagement.models.LeaveType;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Attendance {
    private Long attendanceId;
    private long employeeId;
    private LocalDate date;
    private boolean present;
    private LeaveType leaveType;

}

