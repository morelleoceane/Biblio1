package be.bloc3.biblio1.model;

public enum Grade {
    ASSISTANT("Assistant"),
    CHARGE_DE_COURS("Chargé de cours"),
    PROFESSEUR("Professeur"),
    MAITRE_ASSISTANT("Maître assistant");

    private final String libelle;

    Grade(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
