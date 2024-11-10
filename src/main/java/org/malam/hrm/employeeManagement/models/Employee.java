package org.malam.hrm.employeeManagement.models;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Employee extends Person {
    @NonNull
    private Long employeeId;  // Unique identifier for the employee
    //private String department;    // Department where the employee works
    private String position;      // Job title or position of the employee
    private BigDecimal salary;    // Salary of the employee
    private LocalDate hireDate;   // Date when the employee was hired
    private String employeeStatus; // Employment status (e.g., Active, Inactive)
    private Department department; // Department reference
    private List<EmergencyContact> emergencyContacts; // List of emergency contacts
    //private Employee manager; // Recursive relationship for managerial hierarchy
    private String jobTitle; // Job title of the employee
    private String role; // Role of the employee in the organization

    // Method to assign job title and role


    /**
     * Constructor to initialize all fields, including inherited fields from Person.
     */
    public Employee(Long employeeId,
                    String currentFirstName,
                    String currentLastName,
                    String currentMiddleName,
                    String currentPersonalTitle,
                    String currentSuffix,
                    String currentNickname,
                    Character gender,
                    LocalDate birthDate,
                    BigDecimal height,
                    BigDecimal weight,
                    String mothersMaidenName,
                    String maritalStatus,
                    String nationalId,
                    String kebeleId,
                    String drivingLicenseId,
                    LocalDate currentDrivingLicenseExpireDate,
                    String currentPassportNumber,
                    LocalDate currentPassportExpireDate,
                    BigDecimal totalYearsWorkExperience,
                    String comment,
                    String position,
                    BigDecimal salary,
                    LocalDate hireDate,
                    String employeeStatus){


        super(currentFirstName,
                currentLastName,
                currentMiddleName,
                currentPersonalTitle,
                currentSuffix,
                currentNickname,
                gender,
                birthDate,
                height,
                weight,
                mothersMaidenName,
                maritalStatus,
                nationalId,
                kebeleId,
                drivingLicenseId,
                currentDrivingLicenseExpireDate,
                currentPassportNumber,
                currentPassportExpireDate,
                totalYearsWorkExperience,
                comment);

        this.employeeId = employeeId;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
        this.employeeStatus = employeeStatus;

    }



    // Override the toString method to include employee-specific information
    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", fullName='" + getCurrentFirstName() + " " + getCurrentLastName() + '\'' +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                ", hireDate=" + hireDate +
                ", employeeStatus='" + employeeStatus + '\'' +
                ", department=" + (department != null ? department.getDepartmentName() : "N/A") + // Assuming Department has a getDepartmentName() method
                ", gender=" + getGender() +
                ", birthDate=" + getBirthDate() +
                ", height=" + getHeight() +
                ", weight=" + getWeight() +
                ", nationalId='" + getNationalId() + '\'' +
                ", maritalStatus='" + getMaritalStatus() + '\'' +
                ", currentPersonalTitle='" + getCurrentPersonalTitle() + '\'' +
                ", currentNickname='" + getCurrentNickname() + '\'' +
                ", currentDrivingLicenseId='" + getDrivingLicenseId() + '\'' +
                ", currentPassportNumber='" + getCurrentPassportNumber() + '\'' +
                '}';
    }

    /**
     * Validates the salary of the employee.
     * Throws IllegalArgumentException if the salary is not positive.
     */
    public void validateSalary() {
        if (salary == null || salary.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Salary must be a positive value");
        }
    }

    public String getEmployeeFullName(){
        return getCurrentFirstName() +" "+getCurrentLastName();
    }

    public void addEmployeeDepartment(Department department) {
        this.department = department;
    }

    public void updateEmergencyContacts(List<EmergencyContact> newContacts) {
        this.emergencyContacts = newContacts;
    }

    public void assignJobTitleAndRole(String jobTitle, String role) {
        this.jobTitle = jobTitle;
        this.role = role;
    }

    public void assignDepartment(Department department){
        this.department=department;
    }

}


