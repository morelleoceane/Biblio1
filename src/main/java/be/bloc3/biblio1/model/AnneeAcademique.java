package be.bloc3.biblio1.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "ANNEEACADEMIQUE")

public class AnneeAcademique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "INTITULE",nullable = false,length = 50)
    private String intitule;

    public AnneeAcademique() {}

    public AnneeAcademique(String intitule) {
        this.intitule = intitule;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getIntitule() {
        return intitule;
    }
    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    @Override
    public String toString() {
        return intitule;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AnneeAcademique that = (AnneeAcademique) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return id;
    }

    public LocalDate getDateDebut(){
        return LocalDate.now();
    }

    public LocalDate getDateFin(){
        return LocalDate.now();
    }


}
