package com.example.consultation_service.Repositories;

import com.example.consultation_service.Entities.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation,Long> {}
