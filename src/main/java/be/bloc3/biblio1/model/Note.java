package be.bloc3.biblio1.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "NOTE")

public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "IDETUDIANT", nullable = false,unique = true,length = 6)
    private int idetudiant;

    @Column(name = "IDEVALUATION", nullable = false, unique = true,length = 6)
    private int idevaluation;

    @Column(name = "VALEUR", nullable = false,length = 8)
    private double valeur;

    @Column(name = "COMMENTAIRE", nullable = false,length = 10)
    private String commentaire;

    @Column(name = "DATEENCODAGE" , nullable = false,length = 10)
    private LocalDateTime dateEncodage;

    public Note() {}

    public Note(int idetudiant, int idevaluation, double valeur, String commentaire, LocalDateTime dateEncodage) {
        this.idetudiant = idetudiant;
        this.idevaluation = idevaluation;
        this.valeur = valeur;
        this.commentaire = commentaire;
        this.dateEncodage = dateEncodage;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getIdetudiant() {
        return idetudiant;
    }
    public void setIdetudiant(int idetudiant) {
        this.idetudiant = idetudiant;
    }
    public int getIdevaluation() {
        return idevaluation;
    }
    public void setIdevaluation(int idevaluation) {
        this.idevaluation = idevaluation;
    }
    public double getValeur() {
        return valeur;
    }
    public void setValeur(double valeur) {
        this.valeur = valeur;
    }
    public String getCommentaire() {
        return commentaire;
    }
    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
    public LocalDateTime getDateEncodage() {
        return dateEncodage;
    }
    public void setDateEncodage(LocalDateTime dateEncodage) {
        this.dateEncodage = dateEncodage;
    }

    @Override
    public String toString() {
        return idetudiant + " "+ idevaluation + " " + valeur + " " + commentaire;
    }
}
