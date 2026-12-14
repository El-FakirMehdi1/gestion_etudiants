
# language: fr

Fonctionnalité: Gestion des étudiants via API

  Scénario: Ajouter un étudiant avec succès
    Soit un nouvel étudiant avec le nom "Mehdi" et l'email "mehdi@test.com"
    Quand j'envoie une requête POST pour ajouter cet étudiant
    Alors le code de réponse doit être 201

  Scénario: Refuser un étudiant avec un email déjà utilisé
    Soit un étudiant avec un email déjà enregistré
    Quand j'envoie une requête POST avec ce même email
    Alors le code de réponse doit être 409
    Et le message d'erreur doit être "Cet email est déjà utilisé"

  Scénario: Refuser un étudiant sans nom
    Soit un étudiant avec un nom vide
    Quand j'envoie une requête POST pour ajouter cet étudiant
    Alors le code de réponse doit être 400
    Et le message d'erreur doit être "Le nom est obligatoire"

  Scénario: Ajouter un étudiant avec succès
    Soit un nouvel étudiant avec le nom "Mehdi" et l'email "mehdi@test.com"
    Quand j'envoie une requête POST pour ajouter cet étudiant
    Alors le code de réponse doit être 201
    Et la liste contient 1 étudiant

   Plan du Scénario: Refuser un email invalide
    Soit un nouvel étudiant avec le nom "Karim" et l'email "<email>"
    Quand j'envoie une requête POST pour ajouter cet étudiant
    Alors le code de réponse doit être 400

    Exemples:
      | email       |
      | pas-un-email |
      | karim@       |
