package com.learningjourney.mahi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeResponseDTO {
    private Long id;

    private String username;

    private String email;

    private String address;
}
