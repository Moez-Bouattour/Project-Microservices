package com.example.patient_service.Feign_Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "AUTH-SERVICE")
public interface AuthClient {

    @DeleteMapping("/auth/users/{id}")
    void deleteUser(@PathVariable Long id);
}