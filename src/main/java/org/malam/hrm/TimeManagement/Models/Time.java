package org.malam.hrm.TimeManagement.Models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Time {
    private Long TimeId;
    private Long EmployeeId;
    private LocalDate date;
    private LocalTime clockIn;
    private LocalTime clockOut;
    private double hoursWorked;

    public void calculateHoursWorked() {
        Duration duration = Duration.between(clockIn, clockOut);
        hoursWorked = duration.toHours() + (double) duration.toMinutesPart() / 60.0;
    }

    /*public double calculateHoursWorked(LocalTime clockIn, LocalTime clockOut) {
        Duration duration = Duration.between(clockIn, clockOut);
        return duration.toHours() + (double) duration.toMinutesPart() / 60.0;
    }*/


}
