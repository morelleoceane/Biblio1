
package be.bloc3.biblio1;


// Classe modèle : représentation d'un étudiant
import be.bloc3.biblio1.model.Etudiant;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;



/**
 * Biblio1Controller : la LOGIQUE de l'exercice (listeners et expressions lambda).
 *
 * L'interface (layouts et contrôles) est décrite dans hello-view.fxml.
 * Le FXMLLoader crée cet objet, remplit les attributs marqués @FXML,
 * puis appelle la méthode initialize().
 *
 * Notions mises en oeuvre :
 *  - listeners sur des propriétés (textProperty, selectedProperty, liste observable)
 *  - expressions lambda pour tous les événements
 */
public class Biblio1Controller {

    // ------------------------------------------------------------------
    // ATTRIBUTS LIÉS AU FXML
    // @FXML + un nom IDENTIQUE au fx:id du fichier FXML = le contrôle est injecté ici.
    // Si le nom diffère d'une seule lettre, l'attribut reste null (NullPointerException).
    // ------------------------------------------------------------------

    @FXML
    private TextField txtNom;

    @FXML
    private TextField txtPrenom;

    @FXML
    private TextField txtNumero;

    @FXML
    private TextField txtEmail;

    @FXML
    private ComboBox<String> cbFiliere;

    @FXML
    private ToggleGroup groupeAnnee;      // groupe des boutons radio 1re / 2e / 3e

    @FXML
    private CheckBox chkNews;

    @FXML
    private CheckBox chkReglement;

    @FXML
    private Button btnInscrire;

    @FXML
    private Button btnReset;

    @FXML
    private Button btnQuitter;

    @FXML
    private Button btnExporter;     // BONUS 1

    @FXML
    private Button btnSupprimer;    // BONUS 2

    @FXML
    private Label lblMessage;

    // La ListView contient maintenant des objets Etudiant
    @FXML
    private ListView<Etudiant> listeInscrits;

    @FXML
    private Label lblCompteur;

    // Liste observable des étudiants inscrits (en mémoire pour l'instant)
    // La ListView affichera automatiquement les objets ajoutés ou supprimés.
    private final ObservableList<Etudiant> inscrits =
            FXCollections.observableArrayList();



    /**
     * initialize() est appelée automatiquement APRÈS le chargement du FXML :
     * à ce moment, tous les attributs @FXML sont remplis. C'est ici qu'on
     * complète les contrôles et qu'on branche les listeners et les lambdas.
     */
    @FXML
    private void initialize() {

        // ÉTAPE 3 : on remplit seulement les contrôles.
        // Les listeners et les boutons seront programmés à l'étape 4.

        // Les choix de la liste déroulante (ComboBox).
        cbFiliere.getItems().addAll(
                "Informatique",
                "Comptabilité",
                "Marketing",
                "Droit",
                "Électromécanique"
        );

        // Lie la ListView à la liste observable.
        listeInscrits.setItems(inscrits);

        // Tant que le règlement n'est pas accepté, on ne peut pas s'inscrire.
        btnInscrire.setDisable(true);
    }
}
