package be.bloc3.biblio1.model;

public enum StatutInscription {
    EN_COURS("Assistant"),
    REFUSEE("Refusée"),
    ECHOUEE("Echouée");

    private final String libelle;

    StatutInscription(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
