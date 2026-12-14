
package com.universite.gestion.repository;

import com.universite.gestion.model.Etudiant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class EtudiantRepositoryTest {

    @Autowired
    private EtudiantRepository repository;

    @Test
    void testerAjoutEtudiant() {

        // Création d'un étudiant
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("Mehdi");
        etudiant.setEmail("mehdi@test.com");

        // Enregistrement
        repository.save(etudiant);

        // Vérification
        assertThat(repository.count()).isEqualTo(1);
    }
}
