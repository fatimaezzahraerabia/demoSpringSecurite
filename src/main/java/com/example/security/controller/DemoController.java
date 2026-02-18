package com.example.security.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class DemoController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }

    @GetMapping("/super-admin")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public String superAdminAccess() {
        return "Super Admin Board.";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
    public String adminAccess() {
        return "Admin Board.";
    }

    @GetMapping("/prof")
    @PreAuthorize("hasAnyRole('PROF', 'ADMIN', 'SUPER_ADMIN')")
    public String profAccess() {
        return "Prof Board.";
    }

    @GetMapping("/etudiant")
    @PreAuthorize("hasAnyRole('ETUDIANT', 'PROF', 'ADMIN', 'SUPER_ADMIN')")
    public String etudiantAccess() {
        return "Etudiant Board.";
    }
}
