package com.universite.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;


@Service
public class EtudiantService {
    private final EtudiantRepository repository;
    public EtudiantService(EtudiantRepository repository) {
        this.repository = repository;
    }

    public List<Etudiant> getAllEtudiants(){
        return repository.findAll();
    }

    public Optional<Etudiant> findEtudiantById(Long id){
             return repository.findById(id);
    }

    public Etudiant addEtudiant(Etudiant e) {
    if (e == null || e.getNom() == null || e.getNom().isBlank()
            || e.getEmail() == null || e.getEmail().isBlank()) {
        throw new IllegalArgumentException("Invalid name or email");
    }

    if (repository.findByEmail(e.getEmail()).isPresent()) {
        throw new IllegalArgumentException("Email deja existe");
    }

    return repository.save(e);
    }

    public Etudiant updateEtudiant(Etudiant e, Long id) {
    Optional<Etudiant> ops = repository.findById(id);
    if (ops.isEmpty()) {
        throw new RuntimeException("Etudiant not found");
    }
    Etudiant etudiant = ops.get();
    if (e == null || e.getNom() == null || e.getNom().isBlank()
            || e.getEmail() == null || e.getEmail().isBlank()) {
        throw new IllegalArgumentException("Invalid name or email");
    }
    Optional<Etudiant> otherops = repository.findByEmail(e.getEmail());

    if (otherops.isPresent()
            && !otherops.get().getId().equals(etudiant.getId())) {
        throw new IllegalArgumentException("Email deja existe");
    }
    etudiant.setNom(e.getNom());
    etudiant.setEmail(e.getEmail());

    return repository.save(etudiant);
    }


    public void deleteEtudiant(Long id){
        Optional<Etudiant> ops = repository.findById(id);
        if (ops.isEmpty()){
            throw new RuntimeException("Etudiant Not found");
        }
        repository.deleteById(id);
    }

}
