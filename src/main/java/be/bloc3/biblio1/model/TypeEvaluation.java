package be.bloc3.biblio1.model;

public enum TypeEvaluation {

    INTERROGATION("Interrogation"),
    EXAMEN("Examen"),
    TRAVAIL_PRATIQUE("Travail Pratique"),
    PROJET("Projet");

    private final String libelle;

    TypeEvaluation(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
