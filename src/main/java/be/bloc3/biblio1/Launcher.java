package be.bloc3.biblio1;

import javafx.application.Application;

/**
 * Launcher : le point d'entrée "main" du projet.
 *
 * Pourquoi une classe séparée de Biblio1 ?
 * Quand la classe qui contient main() hérite directement de Application,
 * Java exige que JavaFX soit déjà installé sur le "module path" et peut afficher
 * l'erreur « JavaFX runtime components are missing » (surtout avec un fichier .jar).
 * Une classe Launcher qui n'hérite de rien évite ce contrôle : c'est une astuce classique.
 *
 * C'est cette classe qu'on lance avec la flèche verte Run d'IntelliJ.
 */
public class Launcher {

    public static void main(String[] args) {
        // Démarre JavaFX, qui crée ensuite la fenêtre en appelant la méthode start() de Biblio1.
        Application.launch(Biblio1.class, args);
    }
}