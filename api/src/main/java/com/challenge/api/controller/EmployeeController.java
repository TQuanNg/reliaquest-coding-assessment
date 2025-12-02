package com.challenge.api.controller;

import com.challenge.api.model.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

/**
 * REST Controller for Employee management.
 *
 * <p> All endpoints are protected using a simple API key authentication.
 * Requests must include a header 'X-API-KEY' with the correct value.
 * Unauthorized requests return HTTP 401.
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private static final String API_KEY = "PASSWORD-123456";
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    private void validateApiKey(String apiKey) {
        if (!API_KEY.equals(apiKey)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid API Key");
        }
    }

    @GetMapping
    public List<Employee> getAllEmployees(@RequestHeader("X-API-KEY") String apiKey) {
        validateApiKey(apiKey);
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(
            @PathVariable UUID uuid,
            @RequestHeader("X-API-KEY") String apiKey
    ) {
        validateApiKey(apiKey);

        Employee employee = employeeService.getEmployeeByUuid(uuid);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found");
        }
        return employee;
    }

    @PostMapping
    public Employee createEmployee(
            @RequestBody CreateEmployeeRequest requestBody,
            @RequestHeader("X-API-KEY") String apiKey
    ) {
        validateApiKey(apiKey);

        if (requestBody.getFirstName() == null || requestBody.getLastName() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First and last name required");
        }
        return employeeService.createEmployee(requestBody);
    }
}
