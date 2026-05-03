package com.example.consultation_service.Feign;

import com.example.consultation_service.DTO.PatientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name="PATIENT-SERVICE")
public interface PatientClient {
    @GetMapping("/patients/{id}")
    PatientDTO get(@PathVariable Long id);

    @GetMapping("/patients/search")
    List<PatientDTO> findByName(@RequestParam String name);

    @GetMapping("/patients/{id}")
    PatientDTO getById(@PathVariable Long id);

}