package be.bloc3.biblio1.model;

public enum Role {
    ADMIN("Administrateur"),
    ENSEIGNANT("Enseignant"),
    ETUDIANT("Etudiant"),;

    private final String libelle;

    Role(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
