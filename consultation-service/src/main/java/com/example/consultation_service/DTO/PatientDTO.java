package com.example.consultation_service.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientDTO {

    private Long id;
    private String name;
    private LocalDate birthDate;
    private String phone;
    private String address;
}
