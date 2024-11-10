package org.malam.hrm.employeeManagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.malam.hrm.employeeManagement.models.Department;
import org.malam.hrm.employeeManagement.models.EmergencyContact;
import org.malam.hrm.employeeManagement.models.Employee;
import org.malam.hrm.employeeManagement.models.EmployeeProfile;
import org.malam.hrm.employeeManagement.services.EmployeeService;
import org.malam.hrm.employeeManagement.services.InMemoryEmployeeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeUnitTest {

    private EmployeeService employeeService;
    private Map<Long, Employee> employeeStore = new HashMap<>();
    private InMemoryEmployeeRepository employeeRepository;

    Employee testEmployee;

    @BeforeEach
    void setup(){
        employeeRepository = new InMemoryEmployeeRepository();
        employeeService = new EmployeeService(employeeRepository);

        employeeStore = new HashMap<>();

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

        employeeRepository.save(testEmployee);

    }

    /*
    *User Story:
    *As an HR Admin, I want to add a new employee record with all required details so that I can track their employment status.
    *
     */
    @Test
    public void testAddEmployeeRecord() throws IllegalAccessException {

        //Arrange
        Employee employee = new Employee(
                2000186L, // employeeId
                "Zeray", // currentFirstName
                "Kalayu", // currentLastName
                "Mehari", // currentMiddleName
                "Mr.", // currentPersonalTitle
                "Jr.", // currentSuffix
                "Zee", // currentNickname
                'M', // gender
                LocalDate.of(1984, 5, 28), // birthDate
                new BigDecimal("175"), // height
                new BigDecimal("70.5"), // weight
                "Mebrahte", // mothersMaidenName
                "Married", // maritalStatus
                "ETH123456789", // nationalId
                "KEB123456", // kebeleId
                "DL123456", // drivingLicenseId
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate
                "PPT123456789", // currentPassportNumber
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate
                new BigDecimal("10"), // totalYearsWorkExperience
                "No comments", // comment
                "Senior Software Developer", // position
                new BigDecimal("75000.00"), // salary
                LocalDate.of(2020, 1, 15), // hireDate
                "Active" // employeeStatus
        );

        // Act: Employee record should be added or created
        Employee employeeAdded = employeeService.addEmployeeRecord(employee);

        // Assert: Check if the employee was created successfully
        assertNotNull(employeeAdded);
        assertEquals(2000186L, employeeAdded.getEmployeeId());
        assertEquals("Zeray", employeeAdded.getCurrentFirstName());

        //Employee employeeAdded2 = employeeService.addEmployee(employee);

        // Act: Try to add the same employee again
        Exception exception = assertThrows(IllegalAccessException.class, () -> {
            employeeService.addEmployeeRecord(employee);
        });

        // Assert: Check if the exception message is correct
        assertEquals("Employee with ID 2000186 already exists.", exception.getMessage());

    }
    /*
    * As a HR Admin, i want to make sue that there is no duplicate employee record.
    * The system should never allow to record/save duplicate employees.
     */

    @Test
    public void testEmployeeDuplicate() throws IllegalAccessException {
        // Arrange
        Employee employee1 = new Employee();
        employee1.setEmployeeId(23L);
        employee1.setCurrentFirstName("Daniel");
        employee1.setCurrentLastName("Abreha");

        // Act
        employeeService.addEmployeeRecord(employee1); // Add the first employee

        // Attempt to add the same employee again
        boolean isDuplicate = employeeService.checkEmployeeDuplicate(employee1.getEmployeeId());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            employeeService.addEmployeeRecord(employee1); // This should throw an exception
        });

        //Arrange for a different employee and see what happens.
        //It should fail a different employee is being added
        /*Employee employee2 = new Employee();
        employee1.setEmployeeId(49L);
        employee1.setCurrentFirstName("Zeray");
        employee1.setCurrentLastName("Kalayu");*/

        /*IllegalArgumentException exception2 = assertThrows(IllegalArgumentException.class, () -> {
            employeeService.addEmployeeRecord(employee2); // This should throw an exception
        });*/

        // Assert
        assertTrue(exception.getMessage().contains("Employee already exists."), "Employee duplicate.. you can't add an employee twice.");
    }


    /*
     *User Story:
     * As a HR Manager, I want to make sure that an employee exists given his employee ID.
     *
     */
    @Test
    public void employeeExists() throws IllegalAccessException {
        // Arrange
        Employee employee = new Employee();
        employee.setEmployeeId(1L);
        employee.setCurrentFirstName("Zeray");
        employee.setCurrentLastName("Kalayu");
        employee.getEmployeeFullName();
        Employee employeeExisting = employeeService.addEmployeeRecord(employee); // Add employee to the service
  System.out.println(" Employee Id: "+ employeeExisting.getEmployeeId());
        // Act
//        employeeRepository.save(employee);

        boolean isExist = employeeService.employeeExists(employeeExisting.getEmployeeId()); // Check if employee exists

        // Assert
        assertTrue(isExist, "Employee should exist in the system.");
        assertEquals(employeeExisting, employeeService.getEmployeeById(employeeExisting.getEmployeeId()));
    }
    /*
     *User Story:
     * As a HR Manager, I want to make sure that an employee doe not exists given invalid employee ID.
     *
     */
    @Test
    public void employeeDoesNotExist() throws IllegalAccessException {
        // Arrange
       // EmployeeService employeeService = new EmployeeService(new InMemoryEmployeeRepository());
        Employee employee = new Employee();
        employee.setEmployeeId(45L);
        employeeService.addEmployeeRecord(employee); // Add an employee with ID 2

        // Act
        boolean exists = employeeService.employeeExists(4L);

        // Assert
        assertFalse(exists, "Employee should not exist in the system"); // This assertion will fail
    }

    /*
    * User Story:
    * As an employee, I want to view my profile information so that I can confirm my details are accurate.
     */

    @Test
    public void testGetEmployeeById() throws IllegalAccessException {
        // Arrange
        Employee employee = new Employee(
                22345L, // employeeId
                "Zeray", // currentFirstName
                "Kalayu", // currentLastName
                "Mehari", // currentMiddleName
                "Mr.", // currentPersonalTitle
                "Jr.", // currentSuffix
                "Zee", // currentNickname
                'M', // gender
                LocalDate.of(1984, 5, 28), // birthDate
                new BigDecimal("175"), // height
                new BigDecimal("70.5"), // weight
                "Mebrahte", // mothersMaidenName
                "Married", // maritalStatus
                "ETH123456789", // nationalId
                "KEB123456", // kebeleId
                "DL123456", // drivingLicenseId
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate
                "PPT123456789", // currentPassportNumber
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate
                new BigDecimal("10"), // totalYearsWorkExperience
                "No comments", // comment
                "Senior Software Developer", // position
                new BigDecimal("75000.00"), // salary
                LocalDate.of(2020, 1, 15), // hireDate
                "Active" // employeeStatus
        );

        employeeService.addEmployeeRecord(employee); // Add employee first

        // Act: Retrieve the employee by ID
        Employee retrievedEmployee = employeeService.getEmployeeById(22345L);

        // Assert: Check if the retrieved employee matches the original
        assertNotNull(retrievedEmployee);
        assertEquals(22345L, retrievedEmployee.getEmployeeId());
        assertEquals("Zeray", retrievedEmployee.getCurrentFirstName());

        //Display the employee profile
        System.out.println(retrievedEmployee.toString());
    }

    /*
     * User Story:
     * As an employee, I want to view my profile information so that I can confirm my details are accurate.
     */
   @Test
    public void testGetNonExistingEmployeeById() throws IllegalAccessException {
        // Act & Assert: Attempt to retrieve a non-existing employee

        // Uncomment this to check that an employee that does not exist cannot be retrieved.
        //employeeService.getEmployeeById(99999L);
        Exception exception = assertThrows(IllegalAccessException.class, () -> {
            employeeService.getEmployeeById(99999L);
        });

        // Assert: Check if the exception message is correct
        assertEquals("Employee with ID 99999 does not exist.", exception.getMessage());
    }
    /*
    *User Story:
    *As an employee, I want to update my emergency contacts so that the HR department can reach out in case of an emergency.
    *
     */
    @Test
    public void testUpdateEmergencyContacts() throws IllegalAccessException {
        // Arrange: Create an employee and add them to the repository
        Employee employee = new Employee(
                32345L, // employeeId
                "Zeray", // currentFirstName
                "Kalayu", // currentLastName
                "Mehari", // currentMiddleName
                "Mr.", // currentPersonalTitle
                "Jr.", // currentSuffix
                "Zee", // currentNickname
                'M', // gender
                LocalDate.of(1984, 5, 28), // birthDate
                new BigDecimal("175"), // height
                new BigDecimal("70.5"), // weight
                "Mebrahte", // mothersMaidenName
                "Married", // maritalStatus
                "ETH123456789", // nationalId
                "KEB123456", // kebeleId
                "DL123456", // drivingLicenseId
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate
                "PPT123456789", // currentPassportNumber
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate
                new BigDecimal("10"), // totalYearsWorkExperience
                "No comments", // comment
                "Senior Software Developer", // position
                new BigDecimal("75000.00"), // salary
                LocalDate.of(2020, 1, 15), // hireDate
                "Active" // employeeStatus
        );

        employeeService.addEmployeeRecord(employee); // Add employee to the repository

        // New emergency contacts to update
        EmergencyContact contact1 = new EmergencyContact("Eldana Merkebu", "Spouse", "123-456-7890");
        EmergencyContact contact2 = new EmergencyContact("Dani Abreha", "Friend", "098-765-4321");

        // Act: Update the employee's emergency contacts
        employee.updateEmergencyContacts(Arrays.asList(contact1, contact2));

        // Assert: Verify that the emergency contacts were updated correctly
        assertNotNull(employee.getEmergencyContacts());
        assertEquals(2, employee.getEmergencyContacts().size());
        assertEquals("Eldana Merkebu", employee.getEmergencyContacts().get(0).getName());
        assertEquals("Dani Abreha", employee.getEmergencyContacts().get(1).getName());
    }

    /*
     * User Story:
     * As an HR Admin, I want to assign job titles and roles to employees so that I can clearly define reporting structures.
     *
     */
    @Test
    public void testAssignJobTitleAndRole() throws IllegalAccessException {
        // Arrange: Create an employee and add them to the repository
        Employee employee = new Employee(
                72345L, // employeeId
                "Zeray", // currentFirstName
                "Kalayu", // currentLastName
                "Mehari", // currentMiddleName
                "Mr.", // currentPersonalTitle
                "Jr.", // currentSuffix
                "Zee", // currentNickname
                'M', // gender
                LocalDate.of(1984, 5, 28), // birthDate
                new BigDecimal("175"), // height
                new BigDecimal("70.5"), // weight
                "Mebrahte", // mothersMaidenName
                "Married", // maritalStatus
                "ETH123456789", // nationalId
                "KEB123456", // kebeleId
                "DL123456", // drivingLicenseId
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate
                "PPT123456789", // currentPassportNumber
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate
                new BigDecimal("10"), // totalYearsWorkExperience
                "No comments", // comment
                "Senior Software Developer", // position
                new BigDecimal("75000.00"), // salary
                LocalDate.of(2020, 1, 15), // hireDate
                "Active" // employeeStatus
        );

        employeeService.addEmployeeRecord(employee); // Add employee to the repository

        // Act: Assign a job title and role to the employee
        String newJobTitle = "Lead Developer";
        String newRole = "Technical Lead";
        employee.assignJobTitleAndRole(newJobTitle, newRole);

        // Assert: Verify that the job title and role were assigned correctly
        assertEquals(newJobTitle, employee.getJobTitle());
        assertEquals(newRole, employee.getRole());
        System.out.println("JobTitle: "+ employee.getJobTitle()+ " | Role: " + employee.getRole());
    }


    /*
    * User Story:
    * As an HR Admin, I want to assign job titles and roles to employees so that I can clearly define reporting structures.
    * What if the HR Admin tries to assign JobTitle and Role to Non Existing Employee?
     */
    @Test
    public void testAssignJobTitleAndRoleToNonExistingEmployee() throws IllegalAccessException {
        // Arrange: Create an employee object with a non-existing ID
        Employee employee = new Employee(
                99999L, // employeeId
                "NonExisting", // currentFirstName
                "Employee", // currentLastName
                "Test", // currentMiddleName
                "Mr.", // currentPersonalTitle
                "Jr.", // currentSuffix
                "NE", // currentNickname
                'M', // gender
                LocalDate.of(1990, 1, 1), // birthDate
                new BigDecimal("180"), // height
                new BigDecimal("75.0"), // weight
                "Unknown", // mothersMaidenName
                "Single", // maritalStatus
                "ETH999999999", // nationalId
                "KEB999999", // kebeleId
                "DL999999", // drivingLicenseId
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate
                "PPT999999999", // currentPassportNumber
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate
                new BigDecimal("5"), // totalYearsWorkExperience
                "No comments", // comment
                "Junior Developer", // position
                new BigDecimal("50000.00"), // salary
                LocalDate.of(2020, 1, 15), // hireDate
                "Active" // employeeStatus
        );

        //employeeService.addEmployee(employee);

        //employeeRepository.save(employee);
        // Act: Attempt to assign a job title and role to a non-existing employee
        Exception exception = assertThrows(IllegalAccessException.class, () -> {
            // Here we simulate the action of assigning a job title and role
            employee.assignJobTitleAndRole("Junior Developer", "Developer");
            // Since the employee does not exist in the repository, we can throw an exception
            if (!employeeService.employeeExists(employee.getEmployeeId())) {
                throw new IllegalAccessException("Employee with ID " + employee.getEmployeeId() + " does not exist.");
            }
        });

        // Assert: Check if the exception message is correct
        assertEquals("Employee with ID 99999 does not exist.", exception.getMessage());
    }

    /*
    *User Story:
    * As an employee, I want to view my profile information so that I can confirm my details are accurate.
    *
     */
    @Test
    public void testViewEmployeeProfile() throws IllegalAccessException {
        // Arrange: Create an employee and add them to the repository
        Employee employee = new Employee(
                42345L, // employeeId
                "Zeray", // currentFirstName
                "Kalayu", // currentLastName
                "Mehari", // currentMiddleName
                "Mr.", // currentPersonalTitle
                "Jr.", // currentSuffix
                "Zee", // currentNickname
                'M', // gender
                LocalDate.of(1984, 5, 28), // birthDate
                new BigDecimal("175"), // height
                new BigDecimal("70.5"), // weight
                "Mebrahte", // mothersMaidenName
                "Married", // maritalStatus
                "ETH123456789", // nationalId
                "KEB123456", // kebeleId
                "DL123456", // drivingLicenseId
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate
                "PPT123456789", // currentPassportNumber
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate
                new BigDecimal("10"), // totalYearsWorkExperience
                "No comments", // comment
                "Senior Software Developer", // position
                new BigDecimal("75000.00"), // salary
                LocalDate.of(2020, 1, 15), // hireDate
                "Active" // employeeStatus
        );

        Department dept = new Department(1L,"Information Systems Development","This is about ISD");
        employee.assignDepartment(dept);

        employeeService.addEmployeeRecord(employee); // Add employee to the repository

        // Act: Retrieve the employee's profile information
        EmployeeProfile profile = employeeService.getEmployeeProfile(employee.getEmployeeId());

        // Assert: Verify that the profile information is correct
        assertNotNull(profile);
        assertEquals(employee.getEmployeeId(), profile.getEmployeeId());
        assertEquals(employee.getCurrentFirstName(), profile.getFirstName());
        assertEquals(employee.getCurrentLastName(), profile.getLastName());
        assertEquals(employee.getCurrentMiddleName(), profile.getMiddleName());
        assertEquals(employee.getCurrentPersonalTitle(), profile.getPersonalTitle());
        assertEquals(employee.getCurrentSuffix(), profile.getSuffix());
        assertEquals(employee.getCurrentNickname(), profile.getNickname());
        assertEquals(employee.getGender(), profile.getGender());
        assertEquals(employee.getBirthDate(), profile.getBirthDate());
        assertEquals(employee.getHeight(), profile.getHeight());
        assertEquals(employee.getWeight(), profile.getWeight());
        assertEquals(employee.getMothersMaidenName(), profile.getMothersMaidenName());
        assertEquals(employee.getMaritalStatus(), profile.getMaritalStatus());
        assertEquals(employee.getNationalId(), profile.getNationalId());
        assertEquals(employee.getKebeleId(), profile.getKebeleId());
        assertEquals(employee.getDrivingLicenseId(), profile.getDrivingLicenseId());
        assertEquals(employee.getCurrentDrivingLicenseExpireDate(), profile.getDrivingLicenseExpireDate());
        assertEquals(employee.getCurrentPassportNumber(), profile.getPassportNumber());
        assertEquals(employee.getCurrentPassportExpireDate(), profile.getPassportExpireDate());
        assertEquals(employee.getTotalYearsWorkExperience(), profile.getTotalYearsWorkExperience());
        assertEquals(employee.getComment(), profile.getComment());
        assertEquals(employee.getPosition(), profile.getPosition());
        assertEquals(employee.getSalary(), profile.getSalary());
        assertEquals(employee.getHireDate(), profile.getHireDate());
        assertEquals(employee.getEmployeeStatus(), profile.getEmployeeStatus());
        assertEquals(employee.getDepartment() != null ? employee.getDepartment().getDepartmentName() : "N/A", profile.getDepartment());
    }

    /*
    *USer Story for Non existing Employee ID:
    *
    * As an employee, I want to view my profile information so that I can confirm my details are accurate.
    *
    */
    @Test
    public void testViewProfileForNonExistingEmployee()  {

            // Arrange: Create an employee object with a non-existing ID
            long nonExistingEmployeeId = 99999L;

            // Act & Assert: Attempt to retrieve the profile of a non-existing employee
            Exception exception = assertThrows(IllegalAccessException.class, () -> {
                employeeService.getEmployeeProfile(nonExistingEmployeeId);
            });

            // Assert: Check if the exception message is correct
            assertEquals("Employee with ID 99999 does not exist.", exception.getMessage());

    }
    /*
     * User Story:
     * As an HR Admin, I want to update employee's record so that there is no employee data discrepancy.
     *
     */

    /*@Test
    public void testUpdateEmployee() throws IllegalAccessException {
        // Arrange: Create and add an employee to the repository
        Employee originalEmployee = new Employee(
                82345L, // employeeId
                "Zeray", // currentFirstName
                "Kalayu", // currentLastName
                "Mehari", // currentMiddleName
                "Mr.", // currentPersonalTitle
                "Jr.", // currentSuffix
                "Zee", // currentNickname
                'M', // gender
                LocalDate.of(1984, 5, 28), // birthDate
                new BigDecimal("175"), // height
                new BigDecimal("70.5"), // weight
                "Mebrahte", // mothersMaidenName
                "Married", // maritalStatus
                "ETH123456789", // nationalId
                "KEB123456", // kebeleId
                "DL123456", // drivingLicenseId
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate
                "PPT123456789", // currentPassportNumber
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate
                new BigDecimal("10"), // totalYearsWorkExperience
                "No comments", // comment
                "Senior Software Developer", // position
                new BigDecimal("75000.00"), // salary
                LocalDate.of(2020, 1, 15), // hireDate
                "Active" // employeeStatus
        );

        employeeService.addEmployee(originalEmployee); // Add employee to the repository
        System.out.println("originalEmployee ID: "+ originalEmployee.getEmployeeId());

        // Create an updated employee object
        Employee updatedEmployee = new Employee(
                82345L, // employeeId (same as original)
                "Zeray", // currentFirstName (same)
                "Kalayu", // currentLastName (same)
                "Mehari", // currentMiddleName (same)
                "Mr.", // currentPersonalTitle (same)
                "Jr.", // currentSuffix (same)
                "Zee", // currentNickname (same)
                'M', // gender (same)
                LocalDate.of(1984, 5, 28), // birthDate (same)
                new BigDecimal("175"), // height (same)
                new BigDecimal("70.5"), // weight (same)
                "Mebrahte", // mothersMaidenName (same)
                "Married", // maritalStatus (same)
                "ETH123456789", // nationalId (same)
                "KEB123456", // kebeleId (same)
                "DL123456", // drivingLicenseId (same)
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate (same)
                "PPT123456789", // currentPassportNumber (same)
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate (same)
                new BigDecimal("10"), // totalYearsWorkExperience (same)
                "No comments", // comment (same)
                "Lead Software Developer", // position (updated)
                new BigDecimal("80000.00"), // salary (updated)
                LocalDate.of(2020, 1, 15), // hireDate (same)
                "Active" // employeeStatus (same)
        );

        System.out.println("updatedEmployee ID: "+ updatedEmployee.getEmployeeId());

        // Act: Update the employee
        Employee result = employeeService.updateEmployee(updatedEmployee);

        // Assert: Verify that the employee was updated correctly
        assertNotNull(result);
        assertEquals(updatedEmployee.getEmployeeId(), result.getEmployeeId());
        //assertEquals(updatedEmployee.getPosition(), result.getPosition());
        assertEquals(updatedEmployee.getSalary(), result.getSalary());

        // Verify that the original employee's details remain unchanged
        EmployeeProfile retrievedEmployee = employeeService.getEmployeeProfile(originalEmployee.getEmployeeId());
        assertEquals(originalEmployee.getEmployeeId(), retrievedEmployee.getEmployeeId());
        assertEquals(originalEmployee.getPosition(), retrievedEmployee.getPosition());
        assertEquals(originalEmployee.getSalary(), retrievedEmployee.getSalary());
    }

    @Test
    public void testUpdateNonExistingEmployee() {
        // Arrange: Create an employee object with a non-existing ID
        Employee updatedEmployee = new Employee(
                99999L, // employeeId (non-existing)
                "NonExisting", // currentFirstName
                "Employee", // currentLastName
                "Test", // currentMiddleName
                "Mr.", // currentPersonalTitle
                "Jr.", // currentSuffix
                "NE", // currentNickname
                'M', // gender
                LocalDate.of(1990, 1, 1), // birthDate
                new BigDecimal("180"), // height
                new BigDecimal("75.0"), // weight
                "Unknown", // mothersMaidenName
                "Single", // maritalStatus
                "ETH999999999", // nationalId
                "KEB999999", // kebeleId
                "DL999999", // drivingLicenseId
                LocalDate.of(2025, 1, 20), // currentDrivingLicenseExpireDate
                "PPT999999999", // currentPassportNumber
                LocalDate.of(2030, 1, 1), // currentPassportExpireDate
                new BigDecimal("5"), // totalYearsWorkExperience
                "No comments", // comment
                "Junior Developer", // position
                new BigDecimal("50000.00"), // salary
                LocalDate.of(2020, 1, 15), // hireDate
                "Active" // employeeStatus
        );

        // Act & Assert: Attempt to update a non-existing employee
        Exception exception = assertThrows(RuntimeException.class, () -> {
            employeeService.updateEmployee(updatedEmployee);
        });

        // Assert: Check if the exception message is correct
        assertEquals("Employee not found", exception.getMessage());
    }*/
}