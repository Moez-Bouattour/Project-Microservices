package com.example.auth_service.Services;

import com.example.auth_service.Entities.*;
import com.example.auth_service.Errors.*;
import com.example.auth_service.Feign_Client.ConsultationClient;
import com.example.auth_service.Feign_Client.PatientClient;
import com.example.auth_service.JwtUtil;
import com.example.auth_service.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PatientClient patientClient;

    @Autowired
    private ConsultationClient consultationClient;

    @Autowired
    private JwtUtil jwt;

    @Autowired
    private PasswordEncoder encoder;


    private void validateByRole(RegisterRequest req) {

        Map<String, String> errors = new HashMap<>();

        if (req.getRole() == Role.ROLE_PATIENT) {

            if (req.getBirthDate() == null) {
                errors.put("birthDate", "Birth date is required");

            } else if (!req.getBirthDate().isBefore(LocalDate.now())) {
                errors.put("birthDate", "Birth date must be in the past");
            }

            if (req.getPhone() == null) {
                errors.put("phone", "Phone is required");
            } else if (!req.getPhone().matches("^[0-9]{8}$")){
                errors.put("phone","phone number must be 8 digits");
            }

            if (req.getAddress() == null) {
                errors.put("address", "Address is required");
            }
        }

        if (req.getRole() == Role.ROLE_DOCTOR) {

            if (req.getSpeciality() == null) {
                errors.put("speciality", "Speciality is required");
            }
        }

        if (!errors.isEmpty()) {
            throw new InvalidRegistrationException(errors);
        }
    }
    public Object register(RegisterRequest req) {

        if (repo.existsByName(req.getName())) {
            throw new DuplicateResourceException("Name already exists");
        }

        validateByRole(req);

        User user = null;

        try {

            // create user
            user = new User();
            user.setName(req.getName());
            user.setPassword(encoder.encode(req.getPassword()));
            user.setRole(req.getRole());

            user = repo.save(user);

            // routing role
            if (req.getRole() == Role.ROLE_PATIENT) {

                PatientRequest p = new PatientRequest();
                p.setName(req.getName());
                p.setBirthDate(req.getBirthDate());
                p.setPhone(req.getPhone());
                p.setAddress(req.getAddress());
                p.setUserId(user.getId());

                return patientClient.createPatient(p);

            } else if (req.getRole() == Role.ROLE_DOCTOR) {

                DoctorRequest d = new DoctorRequest();
                d.setName(req.getName());
                d.setSpeciality(req.getSpeciality());
                d.setUserId(user.getId());

                return consultationClient.createDoctor(d);
            } else if(req.getRole() == Role.ROLE_ADMIN){
                return user;
            }

            throw new RoleInvalidException("Invalid role");

        } catch (Exception e) {

            // rollback
            if (user != null) {
                repo.deleteById(user.getId());
            }
            throw new RuntimeException(e.getMessage(),e);
        }
    }

    public String login(String name, String password) {

        User user = repo.findByName(name)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new BadCredentialsExceptionCustom("Bad credentials");
        }

        return jwt.generateToken(user.getName(), user.getRole().name(), user.getId());
    }

    public void delete(Long id){ repo.deleteById(id); }
}