/*
 * module-info.java : le "descripteur de module" du projet.
 *
 * Ce fichier se place DIRECTEMENT dans src/main/java (pas dans un package).
 * Il dit à Java :
 *   - de quels modules JavaFX le projet a besoin (requires),
 *   - quels packages les autres modules ont le droit de voir (exports / opens).
 *
 * Le nom du module (be.bloc3.biblio1) doit être identique à celui utilisé
 * dans <mainClass> du pom.xml.
 */
module be.bloc3.biblio1 {
    // Modules JavaFX
    // Les contrôles JavaFX : Button, TextField, ComboBox, ListView... (amène aussi javafx.graphics)
    requires javafx.controls;

    // Le chargeur FXML : FXMLLoader
    requires javafx.fxml;

    // API Jakarta Persistence (JPA)
    requires jakarta.persistence;

    // Hibernate
    requires org.hibernate.orm.core;

    // Pilote JDBC Oracle (ojdbc17) : son nom de module est com.oracle.database.jdbc
    // (remplace : requires com.microsoft.sqlserver.jdbc;)
    requires com.oracle.database.jdbc;
    requires java.management;

    // IMPORTANT : le FXMLLoader utilise la "réflexion" pour remplir les attributs @FXML
    // du contrôleur (txtNom, btnInscrire...) et appeler ses méthodes.
    // Sans cette ligne, on obtient une InaccessibleObjectException au chargement du FXML.

    // Autoriser JavaFX à accéder au contrôleur FXML
    opens be.bloc3.biblio1 to javafx.fxml;

    // Autoriser Hibernate à accéder à l'entité par réflexion
    opens be.bloc3.biblio1.model to org.hibernate.orm.core;

    // JavaFX doit pouvoir créer la classe Biblio1 (qui hérite de Application) : on exporte le package.
    // Packages accessibles aux autres modules
    exports be.bloc3.biblio1;
    exports be.bloc3.biblio1.model;

}