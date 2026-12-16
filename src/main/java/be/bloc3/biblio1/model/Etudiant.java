
package be.bloc3.biblio1.model;

// Importations JPA
import jakarta.persistence.*;


// ======================================================
// ENTITÉ ETUDIANT
// ======================================================

// @Entity indique à Hibernate que cette classe
// doit être enregistrée dans une table de la base.
// Créer automatiquement la table ETUDIANTS

@Entity     // indique à Hibernate qu'il doit gérer cette classe comme une entité persistante.

// Nom de la table dans la base de données.
@Table(name = "ETUDIANTS")

public class Etudiant {

    // --------------------------------------------------
    // CLÉ PRIMAIRE
    // --------------------------------------------------

    // Identifiant unique généré automatiquement
    // par la base de données.

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // permet de générer automatiquement un identifiant pour chaque étudiant.
    private Long id;


    // --------------------------------------------------
    // INFORMATIONS DE L'ÉTUDIANT
    // --------------------------------------------------

    @Column(name = "NOM", nullable = false, length = 100)
    private String nom;

    @Column(name = "PRENOM", nullable = false, length = 100)
    private String prenom;

    // Le numéro étudiant doit être unique.
    @Column(
            name = "NUMERO",
            nullable = false,
            // permet de demander à la base de données de ne pas accepter deux fois le même numéro.
            // Nous ajoutons également @Column sur les autres champs pour maîtriser les noms et
            // les caractéristiques des colonnes.
            unique = true,
            length = 6
    )
    private String numero;

    @Column(name = "EMAIL", nullable = false, length = 150)
    private String email;

    @Column(name = "FILIERE", nullable = false, length = 100)
    private String filiere;

    @Column(name = "ANNEE_ETUDE", nullable = false, length = 10)
    private String annee;

    // Indique si l'étudiant souhaite recevoir les nouveautés.
    @Column(name = "NEWS", nullable = false)
    private boolean news;

    // Indique si le règlement a été accepté.
    @Column(name = "REGLEMENT", nullable = false)
    private boolean reglement;


    // --------------------------------------------------
    // CONSTRUCTEUR VIDE
    // --------------------------------------------------

    // Obligatoire pour Hibernate (constructeur sans argument).

    public Etudiant() {
    }


    // --------------------------------------------------
    // CONSTRUCTEUR AVEC PARAMÈTRES
    // --------------------------------------------------

    public Etudiant(String nom,
                    String prenom,
                    String numero,
                    String email,
                    String filiere,
                    String annee,
                    boolean news,
                    boolean reglement) {

        this.nom = nom;
        this.prenom = prenom;
        this.numero = numero;
        this.email = email;
        this.filiere = filiere;
        this.annee = annee;
        this.news = news;
        this.reglement = reglement;
    }


    // --------------------------------------------------
    // GETTERS ET SETTERS
    // --------------------------------------------------

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public String getAnnee() {
        return annee;
    }

    public void setAnnee(String annee) {
        this.annee = annee;
    }

    public boolean isNews() {
        return news;
    }

    public void setNews(boolean news) {
        this.news = news;
    }

    public boolean isReglement() {
        return reglement;
    }

    public void setReglement(boolean reglement) {
        this.reglement = reglement;
    }


    // --------------------------------------------------
    // AFFICHAGE D'UN ÉTUDIANT
    // --------------------------------------------------

    // Permet d'afficher facilement l'étudiant
    // dans une ListView JavaFX.

    @Override
    public String toString() {

        return nom.toUpperCase()
                + " "
                + prenom
                + " ("
                + numero
                + ")";
    }
}
