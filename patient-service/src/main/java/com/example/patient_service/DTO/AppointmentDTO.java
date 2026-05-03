package com.example.patient_service.DTO;

import com.example.patient_service.Entity.Patient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDTO {

    private Long id;
    private LocalDate date;
    private String status;

    private Long patientId;
    private Long doctorId;

    private Patient patient;
    private DoctorDTO doctor;
}