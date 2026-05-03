package com.example.auth_service.Feign_Client;

import com.example.auth_service.DTO.PatientDTO;
import com.example.auth_service.Entities.PatientRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PATIENT-SERVICE")
public interface PatientClient {

    @PostMapping("/patients/add")
    PatientDTO  createPatient(@RequestBody PatientRequest req);
}