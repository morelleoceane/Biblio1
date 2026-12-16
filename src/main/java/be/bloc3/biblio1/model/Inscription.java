package be.bloc3.biblio1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "INSCRIPTION")

public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "IDETUDIANT", nullable = false, unique = true, length = 8)
    private int idetudiant;

    @Column(name = "CODEUE" , nullable = false, unique = true, length = 8)
    private String code;

    @Column(name = "ANNEE", nullable = false, length = 10)
    private String annee;

    @Column(name = "STATUT", nullable = false,length = 50)
    private StatutInscription statut;

    @Column(name = "INTITULE", nullable = false,length = 100)
    private String intitule;

    @Column(name = "ECTS", nullable = false,length = 10)
    private int ects;

    @Column(name = "BLOC", nullable = false,length = 50)
    private int block;

    @Column(name = "QUADRI", nullable = false,length = 50)
    private Quadrimestre quadri;

    public Inscription() {}

    public Inscription(int idetudiant,String code, String annee){
        this.idetudiant = idetudiant;
        this.code = code;
        this.annee = annee;
    }

    public int getId() {
        return id;
    }
    public int getIdetudiant() {
        return idetudiant;
    }
    public String getCode() {
        return code;
    }
    public String getAnnee() {
        return annee;
    }
    public StatutInscription getStatut() {
        return statut;
    }
    public String getIntitule() {
        return intitule;
    }
    public int getEcts() {
        return ects;
    }
    public int getBlock() {
        return block;
    }
    public Quadrimestre getQuadri() {
        return quadri;
    }
    public void setId(int id) {
        this.id = id;
    }

    public void setIdetudiant(int idetudiant) {
        this.idetudiant = idetudiant;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public void setAnnee(String annee) {
        this.annee = annee;
    }
    public void setStatut(StatutInscription statut) {
        this.statut = statut;
    }
    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }
    public void setEcts(int ects) {
        this.ects = ects;
    }
    public void setBlock(int block) {
        this.block = block;
    }
    public void setQuadri(Quadrimestre quadri) {
        this.quadri = quadri;
    }
    public void setStatut(String statut) {
        this.statut = StatutInscription.valueOf(statut);
    }

    @Override
    public String toString() {
        return idetudiant + " " + code + " " + annee + " " + statut;
    }
}
