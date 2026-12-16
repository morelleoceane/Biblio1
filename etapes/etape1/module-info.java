/*
 * module-info.java : ÉTAPE 1 (JavaFX seul, pas encore de base de données).
 * Le nom du module (be.bloc3.biblio1) doit être identique à celui utilisé
 * dans <mainClass> du pom.xml.
 */
module be.bloc3.biblio1 {
    // Les contrôles JavaFX (Button, Label, ...) et le chargeur FXML
    requires javafx.controls;
    requires javafx.fxml;

    // Le FXMLLoader utilise la réflexion pour remplir les attributs @FXML
    // du contrôleur : il faut lui "ouvrir" le package.
    opens be.bloc3.biblio1 to javafx.fxml;

    // JavaFX doit pouvoir créer la classe Biblio1 (qui hérite de Application).
    exports be.bloc3.biblio1;
}
