package com.ss.sd.dto;

public record CustomerRequest(
        String name,
        String email,
        String password,
        Long phno,
        String address,
        String role) {
}
