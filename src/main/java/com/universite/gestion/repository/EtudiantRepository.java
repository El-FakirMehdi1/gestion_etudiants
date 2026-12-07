package com.universite.gestion.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.universite.gestion.model.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    public Optional<Etudiant> findByEmail(String email);

}