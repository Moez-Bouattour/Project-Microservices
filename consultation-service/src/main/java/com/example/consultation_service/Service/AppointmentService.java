package com.example.consultation_service.Service;

import com.example.consultation_service.DTO.AppointmentResponse;
import com.example.consultation_service.DTO.PatientDTO;
import com.example.consultation_service.Entities.Appointment;
import com.example.consultation_service.Entities.Doctor;
import com.example.consultation_service.Errors.BadRequestException;
import com.example.consultation_service.Errors.RessourceNotFoundException;
import com.example.consultation_service.Feign.PatientClient;
import com.example.consultation_service.Repositories.AppointmentRepository;
import com.example.consultation_service.Repositories.DoctorRepository;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    DoctorRepository doctorRepo;
    @Autowired
    AppointmentRepository appRepo;
    @Autowired
    PatientClient patientClient;
    @Autowired
    DoctorService doctorService;

    public Appointment createAppointment(Appointment a) {

        try {
            patientClient.get(a.getPatientId());
        } catch (FeignException e) {
            throw new RessourceNotFoundException("Patient not found");
        }

        doctorRepo.findById(a.getDoctorId())
                .orElseThrow(() -> new RessourceNotFoundException("Doctor not found"));

        a.setStatus("PENDING");
        return appRepo.save(a);
    }

    public List<AppointmentResponse> getAppointments() {

        return appRepo.findAll().stream().map(a -> {

            AppointmentResponse res = new AppointmentResponse();

            res.setId(a.getId());
            res.setDate(a.getDate());
            res.setStatus(a.getStatus());

            res.setPatient(patientClient.getById(a.getPatientId()));
            res.setDoctor(doctorService.get(a.getDoctorId()));

            return res;

        }).toList();
    }

    public Appointment get(Long id) {
        return appRepo.findById(id).orElseThrow(() -> new RessourceNotFoundException("Appointment not found"));
    }

    public List<Appointment> getByPatient(Long id) {
        return appRepo.findByPatientId(id);
    }

    public Appointment confirm(Long id) {
        Appointment a = appRepo.findById(id).orElseThrow(() -> new RessourceNotFoundException("Appointment not found"));

        if ("CONFIRMED".equals(a.getStatus()))
            throw new BadRequestException("Already confirmed");

        a.setStatus("CONFIRMED");
        return appRepo.save(a);
    }

    public Appointment update(Long id, Appointment updated) {

        Appointment existing = appRepo.findById(id)
                .orElseThrow(() -> new RessourceNotFoundException("Appointment not found"));

        existing.setPatientId(existing.getPatientId());
        existing.setDoctorId(existing.getPatientId());
        existing.setDate(updated.getDate());

        if ("CONFIRMED".equals(updated.getStatus()))
            throw new BadRequestException("Already confirmed");

        existing.setStatus(updated.getStatus());

        return appRepo.save(existing);
    }

    public List<Appointment> search(String patientName, String doctorName, String speciality, String status, LocalDate date) {

        List<Long> patientIds;
        List<Long> doctorIds;

        if (patientName != null) {
            patientIds = patientClient.findByName(patientName)
                    .stream().map(PatientDTO::getId).toList();
        } else {
            patientIds = null;
        }

        if (doctorName != null) {
            doctorIds = doctorService.search(doctorName, speciality)
                    .stream().map(Doctor::getId).toList();
        } else {
            doctorIds = null;
        }

        return appRepo.findAll().stream()
                .filter(a -> patientIds == null || patientIds.contains(a.getPatientId()))
                .filter(a -> doctorIds == null || doctorIds.contains(a.getDoctorId()))
                .filter(a -> status == null || a.getStatus().equals(status))
                .filter(a -> date == null || a.getDate().equals(date))
                .toList();
    }


}
