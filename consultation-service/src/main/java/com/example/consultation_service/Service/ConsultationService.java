package com.example.consultation_service.Service;

import com.example.consultation_service.Entities.Consultation;
import com.example.consultation_service.Errors.RessourceNotFoundException;
import com.example.consultation_service.Repositories.AppointmentRepository;
import com.example.consultation_service.Repositories.ConsultationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ConsultationService {

    @Autowired
    AppointmentRepository appRepo;
    @Autowired
    ConsultationRepository consRepo;

    public Consultation createConsultation(Consultation c){
        appRepo.findById(c.getAppointmentId())
                .orElseThrow(()->new RessourceNotFoundException("Appointment not found"));
        return consRepo.save(c);
    }

    public List<Consultation> getConsultations() {
        return consRepo.findAll();
    }

    public Consultation get(Long id) {
        return consRepo.findById(id).orElseThrow(() -> new RessourceNotFoundException("Consultation not found"));
    }

    public Consultation update(Long id, Consultation updated) {

        Consultation existing = consRepo.findById(id)
                .orElseThrow(() -> new RessourceNotFoundException("Consultation not found"));

        existing.setAppointmentId(existing.getAppointmentId());
        existing.setNotes(updated.getNotes());
        existing.setPrescription(updated.getPrescription());

        return consRepo.save(existing);
    }

}
