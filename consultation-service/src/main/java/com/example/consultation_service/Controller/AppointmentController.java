package com.example.consultation_service.Controller;

import com.example.consultation_service.DTO.AppointmentResponse;
import com.example.consultation_service.Entities.Appointment;
import com.example.consultation_service.Service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/appointments")
@Tag(name = "Appointment API", description = "Gestion des rendez-vous")
public class AppointmentController {

    @Autowired
    AppointmentService service;

    @PostMapping
    @Operation(summary = "Créer un rendez-vous")
    public Appointment create(@Valid @RequestBody Appointment a){
        return service.createAppointment(a);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un rendez-vous par ID")
    public Appointment one(@PathVariable Long id){ return service.get(id); }

    @GetMapping("/patient")
    @Operation(summary = "Récupérer le rendez-vous d'un patient")
    public List<Appointment> get(@RequestParam Long patientId){
        return service.getByPatient(patientId);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les rendez-vous")
    public List<AppointmentResponse> getAppointments(){
        return service.getAppointments();
    }

    @PutMapping("/{id}/confirm")
    @Operation(summary = "Confirmer un rendez-vous d'un patient")
    public Appointment confirm(@PathVariable Long id){
        return service.confirm(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un rendez-vous")
    public Appointment update(@PathVariable Long id,
                          @Valid @RequestBody Appointment a) {
        return service.update(id, a);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des rendez-vous")
    public List<Appointment> search(
            @RequestParam(required = false) String patientName,
            @RequestParam(required = false) String doctorName,
            @RequestParam(required = false) String specialty,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) LocalDate date
    ) {
        return service.search(patientName, doctorName, specialty, status, date);
    }
}
