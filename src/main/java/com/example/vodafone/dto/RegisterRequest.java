package com.example.vodafone.dto;

import jakarta.validation.constraints.*;


public record RegisterRequest (
        @NotBlank String firstName,
        @NotBlank String lastName,
        @Email @NotBlank String email,
        @NotBlank String phone,

        @NotBlank @Size(min=3, max=30) String username,
        @NotBlank @Size(min=6, max=100) String password
){}

