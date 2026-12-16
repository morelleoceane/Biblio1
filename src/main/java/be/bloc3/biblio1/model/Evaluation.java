package be.bloc3.biblio1.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "EVALUATION")
public class Evaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "IDETUDIANT", nullable = false, unique = true, length = 8)
    private int identifiant;

    @Column(name = "INTITULE" , nullable = false, unique = true, length = 8)
    private String intitule;

    @Column(name = "TYPEEVAL", nullable = false, length = 10)
    private TypeEvaluation typeeval;

    @Column(name = "DATE", nullable = false,length = 50)
    private LocalDate date;

    @Column(name = "PONDERATION", nullable = false,length = 100)
    private double ponderation;

    @Column(name = "NOTEMAX", nullable = false,length = 10)
    private double notemax=20;

    @Column(name = "CODEAA", nullable = false,length = 50)
    private String codeaa;

    @Column(name = "ANNEE", nullable = false,length = 50)
    private String annee;

    public Evaluation() {}

    public Evaluation(int id,String intitule,TypeEvaluation typeeval,LocalDate date,double ponderation, double notemax,String codeaa,String annee) {
        this.id = id;
        this.intitule = intitule;
        this.typeeval = typeeval;
        this.date = date;
        this.ponderation = ponderation;
        this.notemax = notemax;
        this.codeaa = codeaa;
        this.annee = annee;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getIdentifiant() {
        return identifiant;
    }
    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }
    public String getIntitule() {
        return intitule;
    }
    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }
    public TypeEvaluation getTypeeval() {
        return typeeval;
    }
    public void setTypeeval(TypeEvaluation typeeval) {
        this.typeeval = typeeval;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public double getPonderation() {
        return ponderation;
    }
    public void setPonderation(double ponderation) {
        this.ponderation = ponderation;
    }
    public double getNotemax() {
        return notemax;
    }
    public void setNotemax(double notemax) {
        this.notemax = notemax;
    }
    public String getCodeaa() {
        return codeaa;
    }
    public void setCodeaa(String codeaa) {
        this.codeaa = codeaa;
    }
    public String getAnnee() {
        return annee;
    }
    public void setAnnee(String annee) {
        this.annee = annee;
    }

    @Override
    public String toString() {
        return id + " "+intitule;
    }
}
