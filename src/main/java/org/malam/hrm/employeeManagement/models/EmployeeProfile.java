package org.malam.hrm.employeeManagement.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeProfile {
    private Long employeeId;
    private String firstName;
    private String lastName;
    private String middleName;
    private String personalTitle;
    private String suffix;
    private String nickname;
    private char gender;
    private LocalDate birthDate;
    private BigDecimal height;
    private BigDecimal weight;
    private String mothersMaidenName;
    private String maritalStatus;
    private String nationalId;
    private String kebeleId;
    private String drivingLicenseId;
    private LocalDate drivingLicenseExpireDate;
    private String passportNumber;
    private LocalDate passportExpireDate;
    private BigDecimal totalYearsWorkExperience;
    private String comment;
    private String position;
    private BigDecimal salary;
    private LocalDate hireDate;
    private String employeeStatus;
    private String department;

    // Constructor that accepts an Employee object
    public EmployeeProfile(Employee employee) {
        this.employeeId = employee.getEmployeeId();
        this.firstName = employee.getCurrentFirstName();
        this.lastName = employee.getCurrentLastName();
        this.middleName = employee.getCurrentMiddleName();
        this.personalTitle = employee.getCurrentPersonalTitle();
        this.suffix = employee.getCurrentSuffix();
        this.nickname = employee.getCurrentNickname();
        this.gender = employee.getGender();
        this.birthDate = employee.getBirthDate();
        this.height = employee.getHeight();
        this.weight = employee.getWeight();
        this.mothersMaidenName = employee.getMothersMaidenName();
        this.maritalStatus = employee.getMaritalStatus();
        this.nationalId = employee.getNationalId();
        this.kebeleId = employee.getKebeleId();
        this.drivingLicenseId = employee.getDrivingLicenseId();
        this.drivingLicenseExpireDate = employee.getCurrentDrivingLicenseExpireDate();
        this.passportNumber = employee.getCurrentPassportNumber();
        this.passportExpireDate = employee.getCurrentPassportExpireDate();
        this.totalYearsWorkExperience = employee.getTotalYearsWorkExperience();
        this.comment = employee.getComment();
        this.position = employee.getPosition();
        this.salary = employee.getSalary();
        this.hireDate = employee.getHireDate();
        this.employeeStatus = employee.getEmployeeStatus();
        this.department = employee.getDepartment() != null ? employee.getDepartment().getDepartmentName() : "N/A";
    }

}
