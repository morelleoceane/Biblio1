package be.bloc3.biblio1.model;

public enum Quadrimestre {
    Q1("Quadri1"),
    Q2("Quadri2"),
    ANNUEL("Annuel");


    private final String libelle;

    Quadrimestre(String libelle) {
        this.libelle = libelle;
    }

   @Override
   public String toString() {
        return libelle;
    }
}
