package com.example.auth_service.Controller;

import com.example.auth_service.Entities.User;
import com.example.auth_service.Entities.RegisterRequest;
import com.example.auth_service.Services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@Tag(name = "User API", description = "Gestion des users")

public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    @Operation(summary = "Enregistrement d'un user")
    public Object register(@Valid @RequestBody RegisterRequest req) {return service.register(req);}

    @PostMapping("/login")
    @Operation(summary = "Login d'un user")
    public Map<String, String> login(@RequestBody User user) {

        String token = service.login(user.getName(), user.getPassword());

        Map<String, String> res = new HashMap<>();
        res.put("token", token);

        return res;
    }

    @DeleteMapping("/users/{id}")
    @Operation(summary = "Supprimer un user")
    public void delete(@PathVariable Long id){ service.delete(id); }

}
