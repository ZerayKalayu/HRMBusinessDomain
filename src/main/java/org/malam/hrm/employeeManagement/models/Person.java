package org.malam.hrm.employeeManagement.models;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;


@EqualsAndHashCode(callSuper = false)
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    @NonNull
    private Long PersonId;
    @NonNull
    private String currentLastName;
    @NonNull
    private String currentFirstName;
    private String currentMiddleName;
    private String currentPersonalTitle;
    private String currentSuffix;
    private String currentNickname;

    private Character gender;
    private LocalDate birthDate;
    private BigDecimal height;
    private BigDecimal weight;
    private String mothersMaidenName;

    private String maritalStatus;
    private String nationalId;
    private String kebeleId;
    private String drivingLicenseId;
    private LocalDate currentDrivingLicenseExpireDate;
    private String currentPassportNumber;
    private LocalDate currentPassportExpireDate;
    private BigDecimal totalYearsWorkExperience;
    private String comment;

    // Constructor with all fields
    public Person(String currentFirstName,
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
                  String comment) {
        this.currentFirstName = currentFirstName;
        this.currentLastName = currentLastName;
        this.currentMiddleName = currentMiddleName;
        this.currentPersonalTitle = currentPersonalTitle;
        this.currentSuffix = currentSuffix;
        this.currentNickname = currentNickname;
        this.gender = gender;
        this.birthDate = birthDate;
        this.height = height;
        this.weight = weight;
        this.mothersMaidenName = mothersMaidenName;
        this.maritalStatus = maritalStatus;
        this.nationalId = nationalId;
        this.kebeleId = kebeleId;
        this.drivingLicenseId = drivingLicenseId;
        this.currentDrivingLicenseExpireDate=currentDrivingLicenseExpireDate;
        this.currentPassportNumber = currentPassportNumber;
        this.currentPassportExpireDate = currentPassportExpireDate;
        this.totalYearsWorkExperience = totalYearsWorkExperience;
        this.comment = comment;
    }


    public void setGender(Character gender) {
        if (gender == 'M' || gender == 'F' || gender == 'O') {
            this.gender = gender;
        } else {
            throw new IllegalArgumentException("Gender must be 'M', 'F', or 'O'");
        }
    }

    public void setMaritalStatus(String maritalStatus) {
        if ("Single".equals(maritalStatus) || "Married".equals(maritalStatus) ||
                "Divorced".equals(maritalStatus) || "Widowed".equals(maritalStatus)) {
            this.maritalStatus = maritalStatus;
        } else {
            throw new IllegalArgumentException("Invalid marital status");
        }
    }

    public void setHeight(BigDecimal height) {
        if (height.compareTo(BigDecimal.ZERO) > 0) {
            this.height = height;
        } else {
            throw new IllegalArgumentException("Height must be a positive value");
        }
    }

    @Override
    public String toString() {
        return "Person{" +
                "fullName='" + currentFirstName + " " + currentLastName + '\'' +
                ", gender=" + gender +
                ", birthDate=" + birthDate +
                '}';
    }

}


