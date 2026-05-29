package com.learningjourney.mahi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
    boolean success;
    EmployeeResponseDTO employee;
    String message;
    String action;
    LocalDateTime dateTime;
}
