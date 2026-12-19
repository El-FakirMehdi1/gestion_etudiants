
package com.universite.gestion.cucumber;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;

import io.cucumber.java.Before;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Soit;

public class ApiSteps {

    @Autowired
    private EtudiantRepository repository;

    @Value("${local.server.port}")
    private int port;

    private HttpResponse<String> response;
    private String nom;
    private String email;

    private final HttpClient client = HttpClient.newHttpClient();

    @Soit("un nouvel étudiant avec le nom {string} et l'email {string}")
    public void nouvelEtudiant(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }

    @Quand("j'envoie une requête POST pour ajouter cet étudiant")
    public void ajouterEtudiant() throws Exception {

        String json = """
                {
                    "nom": "%s",
                    "email": "%s"
                }
                """.formatted(nom, email);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + port + "/api/etudiants"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
    }

    @Alors("le code de réponse doit être {int}")
    public void verifierCode(int code) {
        assertEquals(code, response.statusCode());
    }

    @Soit("un étudiant avec un email déjà enregistré")
    public void emailDejaEnregistre() {
        repository.deleteAll();

        repository.save(
                new Etudiant("Mehdi", "mehdi@test.com")
        );

        nom = "Autre étudiant";
        email = "mehdi@test.com";
    }

    @Quand("j'envoie une requête POST avec ce même email")
    public void ajouterAvecEmailExistant() throws Exception {
        ajouterEtudiant();
    }

    @Soit("un étudiant avec un nom vide")
    public void nomVide() {
        nom = "";
        email = "anonyme@test.com";
    }
    @Alors("le message d'erreur doit être {string}")
    public void verifierMessageErreur(String message) {
    assertTrue(response.body().contains(message));
    }
    @Alors("la liste contient {int} étudiant")
    public void verifierNombreEtudiants(int nombre) {
    assertEquals(nombre, repository.count());
    }
    @Before
    public void nettoyerBase() {
    repository.deleteAll();
    }
    @Soit("aucun étudiant n'est enregistré")
    public void aucunEtudiantNestEnregistre() {
    repository.deleteAll();
    }

    @Soit("l'étudiant {string} avec l'email {string} existe")
    public void etudiantExiste(String nom, String email) {
    repository.save(new Etudiant(nom, email));
    }
}
