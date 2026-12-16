package be.bloc3.biblio1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "SECTION")
public class Section {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "CODE",
            nullable = false,
            unique = true,
            length = 9
            )
    private String code;


    @Column(name = "INTITULE",nullable = false,length = 100)
    private String intitule;

    @Column(name = "NUMDEPART", nullable = false,length = 150)
    private int numdepart;

    public Section() {}

    public Section(String code, String intitule, int numdepart) {
        this.code = code;
        this.intitule = intitule;
        this.numdepart = numdepart;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public String getIntitule() {
        return intitule;
    }
    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }
    public int getNumdepart() {
        return numdepart;
    }
    public void setNumdepart(int numdepart) {
        this.numdepart = numdepart;
    }

    @Override
    public String toString() {
        return intitule + " " + numdepart + " " + code;

    }
}
