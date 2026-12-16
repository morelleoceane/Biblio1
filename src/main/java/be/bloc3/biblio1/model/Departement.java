package be.bloc3.biblio1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "DEPARTEMENT")
public class Departement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "NOM", nullable = false, length = 150)
    private String nom;

    @Column(name = "TELSECRET", nullable = false , length = 100)
    private String telefon;

    @Column(name = "NUMERO",
            nullable = false,
            unique = true,
            length = 6)
    private String numero;


    public Departement() {}


    public Departement(String nom, String telefon, String numero) {
        this.nom = nom;
        this.telefon = telefon;
        this.numero = numero;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getTelefon() {
        return telefon;
    }
    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return nom.toUpperCase()
                + " "
                + nom
                + " ("
                + numero
                + ")";
    }

}

