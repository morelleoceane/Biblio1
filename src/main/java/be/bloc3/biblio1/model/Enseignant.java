package be.bloc3.biblio1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ENSEIGNANTS")
public class Enseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING) // Recommandé si Grade est un Enum
    @Column(name = "GRADE", nullable = false, length = 100)
    private Grade grade;

    @Column(name = "NUMDEPT", nullable = false)
    private int numDept;

    @Column(
            name = "MATRICULE", // Correction de la faute de frappe
            nullable = false,
            unique = true,
            length = 6
    )
    private String matricule;

    public Enseignant() {}

    public Enseignant(Grade grade, String matricule, int numDept) {
        this.grade = grade;
        this.matricule = matricule;
        this.numDept = numDept;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public int getNumDept() {
        return numDept;
    }

    public void setNumDept(int numDept) {
        this.numDept = numDept;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) { // Ajout du paramètre manquant
        this.grade = grade;
    }

    @Override
    public String toString() {
        return grade + " " + matricule + " " + numDept;
    }
}
