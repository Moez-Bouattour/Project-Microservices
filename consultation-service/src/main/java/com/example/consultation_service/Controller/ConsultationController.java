package com.example.consultation_service.Controller;

import com.example.consultation_service.Entities.Consultation;
import com.example.consultation_service.Service.ConsultationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultations")
@Tag(name = "Consultation API", description = "Gestion des consultations")
public class ConsultationController {

    @Autowired
    ConsultationService service;

    @GetMapping
    @Operation(summary = "Récupérer tous les consultations")
    public List<Consultation> getAll(){
        return service.getConsultations();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une consultation par ID")
    public Consultation one(@PathVariable Long id){ return service.get(id); }

    @PostMapping
    @Operation(summary = "Créer une consultation")
    public Consultation createConsultation(@Valid @RequestBody Consultation c){
        return service.createConsultation(c);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une consultation")
    public Consultation update(@PathVariable Long id,
                              @Valid @RequestBody Consultation c) {
        return service.update(id, c);
    }


}
