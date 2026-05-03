package com.example.consultation_service.Repositories;

import com.example.consultation_service.Entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    boolean existsByName(String name);

    List<Doctor> findByNameContainingIgnoreCase(String name);

    List<Doctor> findBySpecialityContainingIgnoreCase(String speciality);
}
