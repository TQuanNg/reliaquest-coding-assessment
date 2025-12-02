package com.challenge.api.service;

import com.challenge.api.model.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
public class EmployeeService {

    private final Map<UUID, Employee> employeeStore = new HashMap<>();

    @PostConstruct
    private void init() {
        seedMockEmployees();
    }

    private void seedMockEmployees() {
        addMockEmployee("Tan", "Nguyen", "Software Engineer", 25);
        addMockEmployee("Lionel", "Messi", "Footballer", 38);
        addMockEmployee("Cristiano", "Ronaldo", "Footballer", 41);
    }

    private void addMockEmployee(String firstName, String lastName, String jobTitle, int age) {
        EmployeeImpl employee = new EmployeeImpl();

        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setFullName(firstName + " " + lastName);
        employee.setJobTitle(jobTitle);
        employee.setAge(age);
        employee.setSalary(80000);
        employee.setEmail(firstName.toLowerCase() + "@reliaquest.com");
        employee.setContractHireDate(Instant.now());

        employeeStore.put(employee.getUuid(), employee);
    }


    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeStore.values());
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        if (uuid == null) {
            throw new IllegalArgumentException("UUID cannot be null");
        }

        Employee employee = employeeStore.get(uuid);

        if (employee == null) {
            throw new NoSuchElementException("Employee not found for UUID: " + uuid);
        }

        return employee;
    }

    public Employee createEmployee(CreateEmployeeRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }

        if (request.getFirstName() == null || request.getFirstName().isBlank()) {
            throw new IllegalArgumentException("First name is required");
        }

        if (request.getLastName() == null || request.getLastName().isBlank()) {
            throw new IllegalArgumentException("Last name is required");
        }

        if (request.getAge() == null || request.getAge() <= 0) {
            throw new IllegalArgumentException("Invalid age");
        }

        if (request.getSalary() == null || request.getSalary() < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        if (request.getEmail() == null || !request.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        EmployeeImpl employee = new EmployeeImpl();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(request.getFirstName() + " " + request.getLastName());
        employee.setSalary(request.getSalary());
        employee.setAge(request.getAge());
        employee.setEmail(request.getEmail());
        employee.setJobTitle(request.getJobTitle());
        employee.setContractHireDate(Instant.now());

        employeeStore.put(employee.getUuid(), employee);
        return employee;
    }

    /**
     * Clears the employee store and re-seeds it with default mock employees.
     * Intended for test reset use only.
     */

    public void clearEmployees() {
        employeeStore.clear();
        seedMockEmployees();
    }
}
