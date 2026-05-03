package com.example.consultation_service.DTO;

import com.example.consultation_service.Entities.Doctor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentResponse {

    private Long id;
    private LocalDate date;
    private String status;

    private PatientDTO patient;
    private Doctor doctor;
}