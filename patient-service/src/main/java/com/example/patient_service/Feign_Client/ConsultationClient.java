package com.example.patient_service.Feign_Client;

import com.example.patient_service.DTO.AppointmentDTO;
import com.example.patient_service.DTO.DoctorDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@FeignClient(name = "CONSULTATION-SERVICE")
public interface ConsultationClient {
    @GetMapping("/appointments/patient")
    List<AppointmentDTO> getAppointments(@RequestParam Long patientId);

    @GetMapping("/doctors/{id}")
    DoctorDTO getDoctor(@PathVariable Long id);
}