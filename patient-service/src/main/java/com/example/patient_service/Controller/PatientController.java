package com.example.patient_service.Controller;

import com.example.patient_service.DTO.PatientRequest;
import com.example.patient_service.Entity.Patient;
import com.example.patient_service.Service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/patients")
@Tag(name = "Patient API", description = "Gestion des patients")
public class PatientController {

    @Autowired
    PatientService service;

    @GetMapping
    @Operation(summary = "Récupérer tous les patients")
    public List<Patient> all(){ return service.getAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un patient par ID")
    public Patient one(@PathVariable Long id){ return service.get(id); }

    @PostMapping("/add")
    @Operation(summary = "Créer un patient")
    public Patient create(@Valid @RequestBody Patient p){ return service.save(p); }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un patient")
    public Patient update(@PathVariable Long id,
                          @Valid @RequestBody Patient p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un patient")
    public void delete(@PathVariable Long id){ service.delete(id); }

    @GetMapping("/{id}/full")
    @Operation(summary = "Récupérer le dossier médical d'un patient")
    public Map<String,Object> full(@PathVariable Long id){
        return service.full(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des patients")
    public List<Patient> search(@RequestParam(required = false) String name, @RequestParam(required = false) String phone) {
        return service.search(name, phone);
    }

}