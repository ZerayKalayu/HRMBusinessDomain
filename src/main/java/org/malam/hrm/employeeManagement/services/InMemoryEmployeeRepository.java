package org.malam.hrm.employeeManagement.services;

import org.malam.hrm.employeeManagement.models.Employee;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryEmployeeRepository {

    private final Map<Long, Employee> employeeStore = new HashMap<>();

    // Method to save an employee
    public Employee save(Employee employee) {
        employeeStore.put(employee.getEmployeeId(), employee);
        return employee;
    }

    // Method to find an employee by ID
    public Optional<Employee> findById(Long employeeId) {
        return Optional.ofNullable(employeeStore.get(employeeId));
    }

    // Method to check if an employee exists
    public boolean existsById(Long employeeId) {
        return employeeStore.containsKey(employeeId);
    }

    //Method to update the existing employee's record.

    public Employee update(Employee updatedEmployee) {
        if (!existsById(updatedEmployee.getEmployeeId())) {
            throw new RuntimeException("Employee not found");
        }
        employeeStore.put(updatedEmployee.getEmployeeId(), updatedEmployee);
        return updatedEmployee;
    }

    // Method to delete an employee by ID
    public void deleteById(Long employeeId) {
        employeeStore.remove(employeeId);
    }

    // Additional methods can be added as needed
}
