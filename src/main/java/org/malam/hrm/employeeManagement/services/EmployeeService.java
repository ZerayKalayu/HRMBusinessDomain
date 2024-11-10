package org.malam.hrm.employeeManagement.services;

import org.malam.hrm.employeeManagement.models.Employee;
import org.malam.hrm.employeeManagement.models.EmployeeProfile;

import java.util.*;

public class EmployeeService {

    // In-memory store for Employee objects
    private  Map<Long, Employee> employeeStore = new HashMap<>();
    private  InMemoryEmployeeRepository employeeRepository = new InMemoryEmployeeRepository();

    private List<Employee> employeeList = new ArrayList<>();

    public EmployeeService(InMemoryEmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeService() {
        this.employeeList = new ArrayList<>(); // Initialize the employee list
    }

        public Employee addEmployeeRecord(Employee employee) throws IllegalAccessException {

        // Ensure the employee details are not empty
        if (employee == null) {
            throw new IllegalArgumentException("Employee details cannot be empty");
        }

        //Throw an exception if the user tries to add the employee twice.
            if (employeeRepository.existsById(employee.getEmployeeId())) {
                throw new IllegalArgumentException("Employee already exists.");
            }
            return employeeRepository.save(employee);
    }

    /**
     * Updates an existing employee record.
     *
     * @param updatedEmployee the employee object containing updated information
     * @return the updated Employee object
     * @throws RuntimeException if the employee is not found
     * @throws IllegalArgumentException if the salary is invalid
     */
    public Employee updateEmployee(Employee updatedEmployee) {
        // Validate the updated employee's salary
        updatedEmployee.validateSalary();

        // Check if the employee exists in the repository
        if (!employeeRepository.existsById(updatedEmployee.getEmployeeId())) {
            throw new RuntimeException("Employee not found");
        }

        // Update the employee record in the repository
        return employeeRepository.update(updatedEmployee);
    }


    // Get all employees
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeList); // Return a copy of the employee list
    }

    // Get an employee by ID
    // Updated method to get an employee by ID
    public Employee getEmployeeById(Long employeeId) throws IllegalAccessException {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalAccessException("Employee with ID " + employeeId + " does not exist."));
    }

    // Delete an employee
    public void deleteEmployee(String id) {
        employeeList.removeIf(employee -> employee.getEmployeeId().equals(id)); // Remove employee by ID
    }

    public Employee readEmployee(Long employeeId) {
        // Retrieve employee from store or throw exception if not found
        Employee employee = employeeStore.get(employeeId);
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found");
        }
        return employee;
    }

    public boolean employeeExists(Long employeeId) {
        return employeeRepository.existsById(employeeId);
    }

    public EmployeeProfile getEmployeeProfile(long employeeId) throws IllegalAccessException {
        Optional<Employee> employeeOptional = employeeRepository.findById(employeeId);
        if (!employeeOptional.isPresent()) {
            throw new IllegalAccessException("Employee with ID " + employeeId + " does not exist.");
        }
        Employee employee = employeeOptional.get();
        // Convert Employee to EmployeeProfile and return
        return new EmployeeProfile(employee);
    }


    public boolean checkEmployeeDuplicate(Long employeeId) {
        return employeeRepository.existsById(employeeId);
    }
}


