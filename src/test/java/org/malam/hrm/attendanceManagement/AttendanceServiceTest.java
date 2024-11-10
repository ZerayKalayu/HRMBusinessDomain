package org.malam.hrm.attendanceManagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.malam.hrm.AttendanceManagement.models.Attendance;
import org.malam.hrm.AttendanceManagement.services.AttendanceService;
import org.malam.hrm.employeeManagement.models.Employee;
import org.malam.hrm.leaveManagement.models.LeaveType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AttendanceServiceTest {
    private   AttendanceService attendanceService;
    private Employee testEmployee;

    @BeforeEach
    void setup(){
        attendanceService = new AttendanceService();

        // Add a test employee to the in-memory repository
        testEmployee = new Employee(
                12345L,
                "Zeray",
                "Kalayu",
                "Mehari",
                "Mr.",
                "Jr.",
                "Zee",
                'M',
                LocalDate.of(1984, 5, 28),
                new BigDecimal("175"),
                new BigDecimal("70.5"),
                "Mebrahte",
                "Married",
                "ETH123456789",
                "KEB123456",
                "DL123456",
                LocalDate.of(2025, 1, 20),
                "PPT123456789",
                LocalDate.of(2030, 1, 1),
                new BigDecimal("10"),
                "No comments",
                "Senior Software Developer",
                new BigDecimal("75000.00"),
                LocalDate.of(2020, 1, 15),
                "Active"
        );
    }

    /*
    private Long attendanceId;
    private long employeeId;
    private LocalDate date;
    private String status;
    private LeaveType leaveType;
     */

    /*
    * As a System Admin, I want make sure that the Attendance Management System
    * records and stores the employee attendance in the database.
     */

    @Test
    public void testRecordAttendance() {
        //AttendanceService attendanceService = new AttendanceService();

        Attendance attendance1 = new Attendance();
        attendance1.setDate(LocalDate.of(2023, 11, 7));
        attendance1.setPresent(false);


        attendanceService.recordAttendance(testEmployee.getEmployeeId(), attendance1);

        List<Attendance> retrievedAttendances = attendanceService.getEmployeeAttendanceRecords(testEmployee.getEmployeeId());

        assertEquals(1, retrievedAttendances.size());
        assertEquals(attendance1, retrievedAttendances.get(0));
    }

    /*
    * As a HR Admin, I want to retrieve Employee's attendance and view the status.
     */

    @Test
    public void testRecordAndRetrieveAttendance() {
        //AttendanceService attendanceService = new AttendanceService();

        Attendance attendance1 = new Attendance();
        attendance1.setDate(LocalDate.of(2023, 11, 7));
        attendance1.setPresent(false);

        Attendance attendance2 = new Attendance();
        attendance2.setDate(LocalDate.of(2023, 11, 8));
        attendance2.setPresent(true);
        attendance2.setLeaveType(LeaveType.SICK_LEAVE);

        attendanceService.recordAttendance(testEmployee.getEmployeeId(), attendance1);
        attendanceService.recordAttendance(testEmployee.getEmployeeId(), attendance2);

        List<Attendance> retrievedAttendances = attendanceService.getEmployeeAttendanceRecords(testEmployee.getEmployeeId());

        assertEquals(2, retrievedAttendances.size());
        assertEquals(attendance1, retrievedAttendances.get(0));
        assertEquals(attendance2, retrievedAttendances.get(1));
    }
}
