package com.example.patient_service.Service;

import com.example.patient_service.DTO.AppointmentDTO;
import com.example.patient_service.DTO.DoctorDTO;
import com.example.patient_service.Entity.Patient;
import com.example.patient_service.Errors.DuplicateResourceException;
import com.example.patient_service.Errors.PatientNotFoundException;
import com.example.patient_service.Feign_Client.AuthClient;
import com.example.patient_service.Feign_Client.ConsultationClient;
import com.example.patient_service.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PatientService {

    @Autowired
    PatientRepository repo;
    @Autowired
    ConsultationClient client;
    @Autowired
    AuthClient authClient;

    public List<Patient> getAll() {
        return repo.findAll();
    }

    public Patient get(Long id) {
        return repo.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found"));
    }

    public Patient save(Patient req)
    {

        if (repo.existsByName(req.getName())) {
            throw new DuplicateResourceException("Name already exists");
        }

        Patient p = new Patient();
        p.setName(req.getName());
        p.setPhone(req.getPhone());
        p.setAddress(req.getAddress());
        p.setBirthDate(req.getBirthDate());
        p.setUserId(req.getUserId());

        return repo.save(p);
    }

    public Patient update(Long id, Patient updated) {

        Patient existing = repo.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found"));

        existing.setName(existing.getName());
        existing.setBirthDate(updated.getBirthDate());
        existing.setPhone(updated.getPhone());
        existing.setAddress(updated.getAddress());

        return repo.save(existing);
    }

    public void delete(Long id)
    {
        Patient p = repo.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found"));

        Long userId = p.getUserId();
        repo.deleteById(id);
        authClient.deleteUser(userId);
    }

    public Map<String, Object> full(Long id) {

        Patient p = get(id);

            List<AppointmentDTO> app = client.getAppointments(p.getId());

        // injecter patient + doctor
        app.forEach(a -> {
            a.setPatient(p);

            if (a.getDoctor() == null && a.getDoctorId() != null) {
                a.setDoctor(client.getDoctor(a.getDoctorId()));
            }
        });

        Map<String, Object> res = new HashMap<>();
        res.put("patient", p);
        res.put("appointments", app);

        return res;
    }

    public List<Patient> search(String name, String phone) {

        return repo.findAll().stream()

                .filter(p -> name == null || name.isEmpty() ||
                        p.getName().toLowerCase().contains(name.toLowerCase()))

                .filter(p -> phone == null || phone.isEmpty() ||
                        p.getPhone().contains(phone))

                .toList();
    }
}
