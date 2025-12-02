package com.challenge.api.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CreateEmployeeRequest {
    private String firstName;
    private String lastName;
    private String jobTitle;
    private Integer salary;
    private Integer age;
    private String email;
}

