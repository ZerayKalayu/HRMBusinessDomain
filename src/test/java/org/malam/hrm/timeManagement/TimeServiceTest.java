package org.malam.hrm.timeManagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.malam.hrm.TimeManagement.Models.Time;
import org.malam.hrm.TimeManagement.services.TimeService;
import org.malam.hrm.employeeManagement.models.Employee;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TimeServiceTest {
    private TimeService timeService;
    private Employee testEmployee;

    @BeforeEach
    void setup(){

        timeService = new TimeService();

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
     * As a System Admin, I want make sure that the Time Management System
     * records and stores the employee Time(clockIn and ClockOut) in the database.
     */

    @Test
    public void testRecordTimeEntry() {
        TimeService timeService = new TimeService();
        Time timeEntry = new Time();
        // ... set time entry details
        timeEntry.setTimeId(1L);
        timeEntry.setEmployeeId(testEmployee.getEmployeeId());
        timeEntry.setDate(LocalDate.of(2024, 11, 7));
        timeEntry.setClockIn(LocalTime.of(9,0));// 9:00 AM
        timeEntry.setClockOut(LocalTime.of(17,0)); // 5:00 PM

        System.out.println("Hours worked: " + timeEntry.getHoursWorked());


        timeService.recordTimeEntry(testEmployee.getEmployeeId(), timeEntry);

        List<Time> timeRecords = timeService.getEmployeeTimeRecords(testEmployee.getEmployeeId());
        assertEquals(1, timeRecords.size());
        assertEquals(timeEntry, timeRecords.get(0));
    }
}
