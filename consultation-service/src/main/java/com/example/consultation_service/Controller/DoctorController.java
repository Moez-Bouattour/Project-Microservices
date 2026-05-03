package com.example.consultation_service.Controller;

import com.example.consultation_service.Entities.Doctor;
import com.example.consultation_service.Service.DoctorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@Tag(name = "Doctor API", description = "Gestion des docteurs")
public class DoctorController {

    @Autowired
    DoctorService service;

    @PostMapping("/add")
    @Operation(summary = "Créer un docteur")
    public Doctor createDoctor(@Valid @RequestBody Doctor d){
        return service.save(d);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un docteur par ID")
    public Doctor one(@PathVariable Long id)
    {
        return service.get(id);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les docteurs")
    public List<Doctor> getDoctors(){
        return service.getDoctors();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un docteur")
    public Doctor update(@PathVariable Long id,
                          @Valid @RequestBody Doctor p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un docteur")
    public void delete(@PathVariable Long id){ service.delete(id); }

    @GetMapping("/search")
    @Operation(summary = "Rechercher des docteurs")
    public List<Doctor> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String speciality
    ) {
        return service.search(name, speciality);
    }
    
}
