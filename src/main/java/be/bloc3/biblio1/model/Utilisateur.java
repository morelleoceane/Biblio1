package be.bloc3.biblio1.model;


import jakarta.persistence.*;

import javax.management.relation.Role;

@Entity
@Table(name ="UTILISATEURS")
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "NOM", nullable = false, length = 100)
    private String nom;

    @Column(name = "PRENOM", nullable = false, length = 100)
    private String prenom;

    @Column(
            name = "IDENTIFIANT",
            nullable = false,
            unique = true,
            length = 6
    )
    private int identifiant;

    @Column(name = "EMAIL", nullable = false, length = 150)
    private String email;

    @Column(name ="MOTDEPASSE", nullable = false,length = 100)
    private String motDePasseHash;

    @Column(name = "ROLE" , nullable = false)
    private Role role;

    public Utilisateur() {}

    private Utilisateur(int identifiant,
                        String nom,
                        String prenom,
                        String email,
                        String motDePasseHash,
                         Role role ) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasseHash = motDePasseHash;
        this.role = role;
    }

    public int getIdentifiant() {
        return identifiant;
    }
    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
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
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getMotDePasseHash() {
        return motDePasseHash;
    }
    public void setMotDePasseHash(String motDePasseHash) {
        this.motDePasseHash = motDePasseHash;
    }
    public Role getRole() {
        return role;
    }
    public void setRole(Role role) {
        this.role = role;
    }

@Override
    public String toString() {
    return nom.toUpperCase()
            + " "
            + prenom
            + " ("
            + identifiant
            + ")";

 }


}
