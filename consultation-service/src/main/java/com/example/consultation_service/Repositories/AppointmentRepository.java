package com.example.consultation_service.Repositories;

import com.example.consultation_service.DTO.AppointmentResponse;
import com.example.consultation_service.Entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment,Long>{
    List<Appointment> findByPatientId(Long patientId);
}
