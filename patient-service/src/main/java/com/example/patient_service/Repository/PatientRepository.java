package com.example.patient_service.Repository;

import com.example.patient_service.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByName(String name);

}