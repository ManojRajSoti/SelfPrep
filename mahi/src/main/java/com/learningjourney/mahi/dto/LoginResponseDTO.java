package com.learningjourney.mahi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
    private  boolean success;
    private String token;
    private String message;
    private String tokenType;
}
