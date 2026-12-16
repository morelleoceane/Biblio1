package be.bloc3.biblio1;

import be.bloc3.biblio1.config.JpaUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * INSCRIPTION DES ÉTUDIANTS À LA BIBLIOTHÈQUE
 *
 * Biblio1 est la classe "Application" : elle crée la fenêtre.
 * Elle ne construit plus l'interface elle-même : c'est le fichier hello-view.fxml
 * qui décrit les layouts et les contrôles, et Biblio1Controller qui contient
 * les listeners et les lambdas (la logique de l'exercice).
 */
public class Biblio1 extends Application {

    // start() est appelée automatiquement par JavaFX. Le Stage est la fenêtre principale.
    @Override
    public void start(Stage stage) throws IOException {

        // Initialiser Hibernate avant d'afficher l'application
        JpaUtil.initialiser();
        // 1. Charger le fichier FXML.
        //    getResource("hello-view.fxml") cherche le fichier DANS LE MÊME PACKAGE que cette classe :
        //    il doit donc se trouver dans  src/main/resources/be/bloc3/biblio1/hello-view.fxml
        FXMLLoader fxmlLoader = new FXMLLoader(Biblio1.class.getResource("hello-view.fxml"));

        // 2. Créer la scène : load() construit toute l'interface décrite dans le FXML
        //    (c'est le BorderPane racine) et crée le contrôleur Biblio1Controller.
        Scene scene = new Scene(fxmlLoader.load(), 840, 600); // racine, largeur, hauteur

        // 3. Configurer et afficher la fenêtre.
        stage.setTitle("Bibliothèque - Inscription des étudiants");
        stage.setScene(scene);
        stage.show();

        // Fermer Hibernate à la fermeture de l'application
        stage.setOnHidden(event -> JpaUtil.fermer());
    }
}