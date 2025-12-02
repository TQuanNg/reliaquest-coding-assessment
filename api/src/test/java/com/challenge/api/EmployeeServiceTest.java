package com.challenge.api;

import com.challenge.api.model.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class EmployeeServiceTest {

    @Autowired
    private EmployeeService employeeService;

    @BeforeEach
    void reset() {
        employeeService.clearEmployees();
    }

    @Test
    @DisplayName("Should initialize with three mock employees")
    void getAllEmployees_shouldInitializeWithThreeMockEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();

        assertEquals(3, employees.size());
    }

    @Test
    void getAllEmployees_shouldReturnSeededEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        assertFalse(employees.isEmpty(), "Employee list should NOT be empty");
    }

    @Test
    @DisplayName("Should return employee when UUID exists")
    void getAllEmployees_shouldReturnEmployeeWhenUuidExists() {
        List<Employee> employees = employeeService.getAllEmployees();
        UUID existingUuid = employees.get(0).getUuid();

        Employee employee = employeeService.getEmployeeByUuid(existingUuid);

        assertNotNull(employee);
        assertEquals(existingUuid, employee.getUuid());
    }

    @Test
    @DisplayName("Should return employee with matching UUID")
    void getEmployeeByUuid_shouldReturnEmployee() {
        Employee first = employeeService.getAllEmployees().get(0);
        Employee employee = employeeService.getEmployeeByUuid(first.getUuid());

        assertNotNull(employee);
        assertEquals(first.getUuid(), employee.getUuid());
    }

    @Test
    @DisplayName("Should throw NoSuchElementException when UUID does not exist")
    void getEmployeeByUuid_shouldThrowExceptionWhenUuidDoesNotExist() {
        UUID nonExistentUuid = UUID.randomUUID();

        NoSuchElementException exception = assertThrows(
                NoSuchElementException.class,
                () -> employeeService.getEmployeeByUuid(nonExistentUuid)
        );

        assertTrue(exception.getMessage().contains("Employee not found for UUID"));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when UUID is null")
    void getEmployeeByUuid_shouldThrowExceptionWhenUuidIsNull() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.getEmployeeByUuid(null)
        );

        assertEquals("UUID cannot be null", exception.getMessage());
    }

    @Test
    @DisplayName("Should return newly created employee by UUID")
    void createEmployee_shouldAddNewEmployee() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "Lamine", "Yamal", "Engineer", 95000, 18, "lamine@gmail.com"
        );

        Employee employee = employeeService.createEmployee(request);

        assertNotNull(employee.getUuid());
        assertEquals("Lamine", employee.getFirstName());
        assertEquals("Yamal", employee.getLastName());
        assertEquals("Engineer", employee.getJobTitle());
        assertEquals(95000, employee.getSalary());
        assertEquals(18, employee.getAge());
        assertEquals("lamine@gmail.com", employee.getEmail());

        List<Employee> all = employeeService.getAllEmployees();
        assertTrue(all.stream().anyMatch(e -> e.getUuid().equals(employee.getUuid())));
    }

    @Test
    @DisplayName("Should set full name correctly")
    void createEmployee_shouldSetFullNameCorrectly() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "David", "Martinez", "Consultant", 80000, 29, "david.martinez@test.com"
        );

        Employee employee = employeeService.createEmployee(request);

        assertEquals("David Martinez", employee.getFullName());
    }

    @Test
    @DisplayName("Should throw exception when request is null")
    void createEmployee_shouldThrowExceptionWhenRequestIsNull() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.createEmployee(null)
        );

        assertEquals("Request cannot be null", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when age is negative")
    void createEmployee_shouldThrowExceptionWhenAgeIsNegative() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "John", "Terry", "Developer", 80000, -5, "john@gmail.com"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.createEmployee(request)
        );

        assertEquals("Invalid age", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when salary is null")
    void createEmployee_shouldThrowExceptionWhenSalaryIsNull() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "John", "Terry", "Developer", null, 30, "john@gmail.com"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.createEmployee(request)
        );

        assertEquals("Salary cannot be negative", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when salary is negative")
    void createEmployee_shouldThrowExceptionWhenSalaryIsNegative() {
        CreateEmployeeRequest request = new CreateEmployeeRequest(
                "John", "Terry", "Developer", -1000, 30, "john@gmail.com"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.createEmployee(request)
        );

        assertEquals("Salary cannot be negative", exception.getMessage());
    }
}
