package com.example.consultation_service.Service;

import com.example.consultation_service.Entities.Doctor;
import com.example.consultation_service.Errors.DuplicateResourceException;
import com.example.consultation_service.Errors.RessourceNotFoundException;
import com.example.consultation_service.Feign.AuthClient;
import com.example.consultation_service.Repositories.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {

    @Autowired
    DoctorRepository doctorRepo;
    @Autowired
    AuthClient client;

    public Doctor save(Doctor req)
    {

        if (doctorRepo.existsByName(req.getName())) {
            throw new DuplicateResourceException("Name already exists");
        }

        Doctor d = new Doctor();
        d.setName(req.getName());
        d.setSpeciality(req.getSpeciality());
        d.setUserId(req.getUserId());

        return doctorRepo.save(d);
    }

    public List<Doctor> getDoctors(){ return doctorRepo.findAll(); }

    public Doctor get(Long id){ return doctorRepo.findById(id).orElseThrow(() -> new RessourceNotFoundException("Doctor not found")); }

    public void delete(Long id)
    {
        Doctor d = doctorRepo.findById(id)
                .orElseThrow(() -> new RessourceNotFoundException("Doctor not found"));

        Long userId = d.getUserId();
        doctorRepo.deleteById(id);
        client.deleteUser(userId);
    }

    public Doctor update(Long id, Doctor updated) {

        Doctor existing = doctorRepo.findById(id)
                .orElseThrow(() -> new RessourceNotFoundException("Doctor not found"));

        existing.setName(existing.getName());
        existing.setSpeciality(updated.getSpeciality());

        return doctorRepo.save(existing);
    }

    public List<Doctor> search(String name, String speciality) {

        if (name != null && !name.isEmpty()) {
            return doctorRepo.findByNameContainingIgnoreCase(name);
        }

        if (speciality != null && !speciality.isEmpty()) {
            return doctorRepo.findBySpecialityContainingIgnoreCase(speciality);
        }

        return doctorRepo.findAll();
    }
}
