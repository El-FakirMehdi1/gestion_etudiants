package com.universite.gestion.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.service.EtudiantService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    @GetMapping("")
    public ResponseEntity<List<Etudiant>> affichertout() {

        List<Etudiant> etudiants = service.getAllEtudiants();

        return ResponseEntity.ok(etudiants);
    }

    @PostMapping
    public ResponseEntity<Etudiant> ajouter(@Valid @RequestBody Etudiant e) {
    Etudiant etudiant = service.addEtudiant(e);
    return ResponseEntity.status(HttpStatus.CREATED).body(etudiant);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> afficherEtudiant(@PathVariable Long id) {
        Optional<Etudiant> etudiant = service.findEtudiantById(id);
        if (etudiant.isPresent()) {
            return ResponseEntity.ok(etudiant.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Etudiant> updateEtudiant(
            @PathVariable Long id,
            @RequestBody Etudiant e) {

        Optional<Etudiant> existing = service.findEtudiantById(id);

        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Etudiant updated = service.updateEtudiant(e, id);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteEtudiant(@PathVariable Long id) {

        Optional<Etudiant> etudiant = service.findEtudiantById(id);

        if (etudiant.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.deleteEtudiant(id);

        return ResponseEntity.noContent().build();
    }

}
