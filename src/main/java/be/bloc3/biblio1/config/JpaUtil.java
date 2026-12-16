package be.bloc3.biblio1.config;

// Importations JPA
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

// Importations Java standard (lecture du fichier db.properties)
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

// ======================================================
// CLASSE UTILITAIRE JPA
// ------------------------------------------------------
// Rôle : démarrer Hibernate UNE SEULE FOIS, fournir des
// EntityManager au DAO, et tout fermer à la fin.
//
// Toutes les méthodes sont "static" : on les appelle
// directement avec JpaUtil.methode(), sans créer d'objet.
// ======================================================

public class JpaUtil {

    // Nom de l'unité de persistance déclarée dans persistence.xml.
    private static final String UNITE = "BiblioPU";

    // Nom du fichier de connexion, placé dans src/main/resources.
    private static final String FICHIER_CONNEXION = "/db.properties";

    // La fabrique d'EntityManager : objet "lourd", créé une seule fois
    // et partagé par toute l'application.
    private static EntityManagerFactory emf;


    // --------------------------------------------------
    // 1. INITIALISATION DE JPA / HIBERNATE
    // --------------------------------------------------
    public static void initialiser() {

        // Ne rien faire si la fabrique existe déjà et est ouverte.
        if (emf == null || !emf.isOpen()) {

            // Lire l'URL, l'utilisateur et le mot de passe dans db.properties.
            Map<String, String> connexion = lireConnexion();

            // Créer la fabrique :
            //  - les réglages FIXES viennent de persistence.xml (pilote, Hibernate...) ;
            //  - les réglages PERSONNELS (URL, compte) viennent de la Map.
            //    Une valeur de la Map remplace la valeur du même nom dans persistence.xml.
            emf = Persistence.createEntityManagerFactory(UNITE, connexion);

            System.out.println("Connexion Hibernate initialisée avec succès ("
                    + connexion.get("jakarta.persistence.jdbc.user") + ").");
        }
    }


    // --------------------------------------------------
    // 2. LECTURE DU FICHIER db.properties
    // --------------------------------------------------
    private static Map<String, String> lireConnexion() {

        Properties fichier = new Properties();

        // getResourceAsStream cherche le fichier dans les ressources du projet
        // (le "/" du début = à la racine de src/main/resources).
        // try-with-resources : le flux est fermé automatiquement.
        try (InputStream in = JpaUtil.class.getResourceAsStream(FICHIER_CONNEXION)) {

            if (in == null) {
                throw new IllegalStateException(
                        "Fichier " + FICHIER_CONNEXION + " introuvable dans src/main/resources.");
            }
            fichier.load(in);

        } catch (IOException e) {
            throw new IllegalStateException("Lecture impossible de " + FICHIER_CONNEXION, e);
        }

        // On traduit nos clés courtes (db.url...) en propriétés JPA standard.
        Map<String, String> connexion = new HashMap<>();
        connexion.put("jakarta.persistence.jdbc.url",      obligatoire(fichier, "db.url"));
        connexion.put("jakarta.persistence.jdbc.user",     obligatoire(fichier, "db.user"));
        connexion.put("jakarta.persistence.jdbc.password", obligatoire(fichier, "db.password"));
        return connexion;
    }

    // Renvoie la valeur d'une clé, ou lève une erreur claire si elle manque.
    private static String obligatoire(Properties fichier, String cle) {
        String valeur = fichier.getProperty(cle);
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalStateException("Clé '" + cle + "' absente ou vide dans db.properties.");
        }
        return valeur.trim();
    }


    // --------------------------------------------------
    // 3. FOURNIR UN ENTITYMANAGER
    // --------------------------------------------------
    // Chaque opération du DAO reçoit son PROPRE EntityManager
    // (objet léger), qu'elle doit fermer elle-même.
    public static EntityManager getEntityManager() {

        // Sécurité : initialiser si ce n'est pas encore fait.
        if (emf == null || !emf.isOpen()) {
            initialiser();
        }
        return emf.createEntityManager();
    }


    // --------------------------------------------------
    // 4. FERMER JPA
    // --------------------------------------------------
    // Appelée à la fermeture de la fenêtre (voir Biblio1.java) :
    // libère les connexions ouvertes vers le serveur Oracle.
    public static void fermer() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("Hibernate fermé.");
        }
    }
}
