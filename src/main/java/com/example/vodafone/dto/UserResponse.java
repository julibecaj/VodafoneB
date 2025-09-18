package com.example.vodafone.dto;

public record UserResponse (
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,


        String username
){}
