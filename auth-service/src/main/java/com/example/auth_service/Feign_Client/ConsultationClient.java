package com.example.auth_service.Feign_Client;

import com.example.auth_service.DTO.DoctorDTO;
import com.example.auth_service.Entities.DoctorRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "CONSULTATION-SERVICE")
public interface ConsultationClient {

    @PostMapping("/doctors/add")
    DoctorDTO createDoctor(@RequestBody DoctorRequest req);
}