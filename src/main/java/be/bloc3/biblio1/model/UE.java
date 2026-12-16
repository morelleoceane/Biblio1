package be.bloc3.biblio1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "UE")
public class UE {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name ="CODE", nullable = false,unique = true,length = 8)
    private String code;

    @Column(name ="INTITULE", nullable = false,length = 100)
    private String intitule;

    @Column(name ="ECTS", nullable = false,length = 8)
    private int ects;

    @Column(name ="BLOC", nullable = false,length = 8)
    private int bloc;

    @Column(name ="QUADRI", nullable = false,length = 5)
    private Quadrimestre quadrim;

    @Column(name ="CODESEC", nullable = false,length = 8)
    private String codeSec;

    public UE() {}


    public UE(String code, String intitule, int ects, int bloc, Quadrimestre quadrim, String codeSec) {
        this.code = code;
        this.intitule = intitule;
        this.ects = ects;
        this.bloc = bloc;
        this.quadrim = quadrim;
        this.codeSec = codeSec;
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
    public int getEts() {
        return ects;
    }
    public void setEts(int ects) {
        this.ects = ects;
    }
    public int getBloc() {
        return bloc;
    }
    public void setBloc(int bloc) {
        this.bloc = bloc;
    }
    public Quadrimestre getQuadrim() {
        return quadrim;
    }
    public void setQuadrim(Quadrimestre quadrim) {
        this.quadrim = quadrim;
    }
    public String getCodeSec() {
        return codeSec;
    }
    public void setCodeSec(String codeSec) {
        this.codeSec = codeSec;
    }

    @Override
    public String toString() {
        return code + " " + intitule + " " + ects + " " + bloc + " " + quadrim+ " " + codeSec;
    }


}
