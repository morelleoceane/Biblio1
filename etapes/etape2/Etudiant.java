package be.bloc3.biblio1.model;

// ÉTAPE 2 : classe Java ordinaire (POJO), SANS annotation JPA.
// Les annotations (@Entity, @Id, @Column...) seront ajoutées à l'étape 6.

// (Étape 6 : on ajoutera ici  import jakarta.persistence.*;)

// ======================================================
// CLASSE MODÈLE ETUDIANT
// Un objet Etudiant = les informations d'UN étudiant inscrit.
// ======================================================

public class Etudiant {

    // --------------------------------------------------
    // CLÉ PRIMAIRE
    // --------------------------------------------------

    // Identifiant unique. Il restera null à l'étape 4 (liste en mémoire) ;
    // à partir de l'étape 6, c'est Oracle qui le générera.

    private Long id;

    // --------------------------------------------------
    // INFORMATIONS DE L'ÉTUDIANT
    // --------------------------------------------------

    private String nom;

    private String prenom;

    // Le numéro étudiant doit être unique.
    private String numero;

    private String email;

    private String filiere;

    private String annee;

    // Indique si l'étudiant souhaite recevoir les nouveautés.
    private boolean news;

    // Indique si le règlement a été accepté.
    private boolean reglement;

    // --------------------------------------------------
    // CONSTRUCTEUR VIDE
    // --------------------------------------------------

    // Constructeur sans argument : il sera obligatoire pour Hibernate (étape 6).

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
