package be.bloc3.biblio1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "AA")

public class AA {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(
            name = "CODE",
            nullable = false,
            unique = true,
            length = 6
    )
    private String code;

    @Column(name = "INTITULE", nullable = false, length = 150)
    private String intitule;

    @Column(name = "VOLUMEHOR", nullable = false, length = 100)
    private int volume;

    @Column(name = "PONDERATION", nullable = false, length = 10)
    private double ponderation;


    @Column(name = "CODEUE", nullable = false, length = 150)
    private String codeue;

    @Column(name = "IDENSEIGNANT", nullable = false,unique = true,length = 5)
    private int idenseignant;

    @Column(name = "NOMENSEIGN", nullable = false,length = 150)
    private String nomenseignant;

    public AA() {}

    public AA(String code, String intitule, int volume, double ponderation,String codeue, int idenseignant, String nomenseignant) {
        this.code = code;
        this.intitule = intitule;
        this.volume = volume;
        this.ponderation = ponderation;
        this.idenseignant = idenseignant;
        this.nomenseignant = nomenseignant;
        this.codeue = codeue;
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
    public int getVolume() {
        return volume;
    }
    public void setVolume(int volume) {
        this.volume = volume;
    }
    public double getPonderation() {
        return ponderation;
    }
    public void setPonderation(double ponderation) {
        this.ponderation = ponderation;
    }
    public String getCodeue() {
        return codeue;
    }
    public void setCodeue(String codeue) {
        this.codeue = codeue;
    }
    public int getIdenseignant() {
        return idenseignant;
    }
    public void setIdenseignant(int idenseignant) {
        this.idenseignant = idenseignant;
    }
    public String getNomenseignant() {
        return nomenseignant;
    }
    public void setNomenseignant(String nomenseignant) {
        this.nomenseignant = nomenseignant;
    }

    @Override
    public String toString() {
        return code + " "+intitule+" "+volume+" "+ponderation+" "+codeue+" "+idenseignant;
    }
}
