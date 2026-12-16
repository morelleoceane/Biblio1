
package be.bloc3.biblio1;

// Classe DAO : communication avec la base de données
import be.bloc3.biblio1.dao.EtudiantDAO;

// Classe modèle : représentation d'un étudiant
import be.bloc3.biblio1.model.Etudiant;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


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

    // Liste observable des étudiants chargés depuis Oracle
    // La ListView affichera automatiquement les objets ajoutés ou supprimés.
    private final ObservableList<Etudiant> inscrits =
            FXCollections.observableArrayList();

    // Objet chargé de communiquer avec la base de données
    private final EtudiantDAO etudiantDAO = new EtudiantDAO();


    /**
     * initialize() est appelée automatiquement APRÈS le chargement du FXML :
     * à ce moment, tous les attributs @FXML sont remplis. C'est ici qu'on
     * complète les contrôles et qu'on branche les listeners et les lambdas.
     */
    @FXML
    private void initialize() {

        // ---------------------------------------------------------------
        // PARTIE 1 : COMPLÉTER LES CONTRÔLES (le FXML ne contient pas les données)
        // ---------------------------------------------------------------

        // Les choix de la liste déroulante (ComboBox).
        cbFiliere.getItems().addAll(
                "Informatique",
                "Comptabilité",
                "Marketing",
                "Droit",
                "Électromécanique"
        );

        // Lie la ListView à la liste observable : plus besoin de rafraîchir l'affichage à la main.
        listeInscrits.setItems(inscrits);

        // Tant que le règlement n'est pas accepté, on ne peut pas s'inscrire.
        btnInscrire.setDisable(true);

        // ---------------------------------------------------------------
        // PARTIE 3 : LISTENERS ET EXPRESSIONS LAMBDA
        // (la partie 2 « layouts » est maintenant dans le fichier FXML)
        // ---------------------------------------------------------------

        // --- 3.1 Numéro d'étudiant : seulement des chiffres, 6 au maximum.
        // Un listener sur une PROPRIÉTÉ reçoit 3 paramètres :
        // la propriété observée (obs), l'ancienne valeur et la nouvelle valeur.
        // Il est appelé à chaque modification du texte.
        // Si le nouveau texte est refusé, on remet l'ancien.
        // "\\d{0,6}" = de 0 à 6 chiffres, rien d'autre.
        txtNumero.textProperty().addListener((obs, ancien, nouveau) -> {
            if (!nouveau.matches("\\d{0,6}")) {
                txtNumero.setText(ancien);
            }
        });

        // --- 3.2 Case « règlement » : active ou désactive le bouton Inscrire.
        // Lambda sur une seule instruction : pas d'accolades.
        // Case cochée (nouveau = true)  -> bouton actif (disable = false).
        chkReglement.selectedProperty().addListener((obs, ancien, nouveau) ->
                btnInscrire.setDisable(!nouveau)
        );

        // --- 3.3 Compteur : réagit aux ajouts (et retraits) dans la liste des inscrits.
        // ListChangeListener est une interface : le cast précise le type de la lambda
        // (addListener existe en plusieurs versions, Java doit savoir laquelle on veut).
        inscrits.addListener((ListChangeListener<Etudiant>) changement -> {
            int n = inscrits.size();
            lblCompteur.setText(
                    n + (n > 1 ? " étudiants inscrits" : " étudiant inscrit")
            );
        });

        // --- 3.4 Touche Entrée : passe au champ suivant.
        // setOnAction est appelé quand on appuie sur Entrée dans un TextField.
        // requestFocus() donne le curseur au contrôle indiqué.
        txtNom.setOnAction(e -> txtPrenom.requestFocus());
        txtPrenom.setOnAction(e -> txtNumero.requestFocus());
        txtNumero.setOnAction(e -> txtEmail.requestFocus());
        txtEmail.setOnAction(e -> cbFiliere.requestFocus());

        // --- 3.5 Runnable : une lambda peut aussi être rangée dans une variable.
        // Elle remet le formulaire à zéro et sera appelée à deux endroits
        // (Réinitialiser et après une inscription réussie) : on évite de dupliquer le code.
        Runnable vider = () -> {
            txtNom.clear();
            txtPrenom.clear();
            txtNumero.clear();
            txtEmail.clear();
            cbFiliere.setValue(null);           // aucune filière choisie
            groupeAnnee.selectToggle(null);     // aucune année choisie
            chkNews.setSelected(false);
            chkReglement.setSelected(false);    // le listener 3.2 redésactive le bouton Inscrire
            txtNom.requestFocus();
        };

        // --- 3.6 Boutons Réinitialiser et Quitter
        btnReset.setOnAction(e -> {
            vider.run();                // on exécute la lambda rangée dans la variable
            lblMessage.setText("");     // on efface aussi le message
        });

        btnQuitter.setOnAction(e -> Platform.exit());   // ferme l'application proprement

        // --- 3.7 Bouton Inscrire : contrôles puis enregistrement
        btnInscrire.setOnAction(e -> {

            String nom = txtNom.getText().trim();
            String prenom = txtPrenom.getText().trim();
            String numero = txtNumero.getText();
            String email = txtEmail.getText().trim().toLowerCase();

            // Chaque contrôle affiche un message et arrête la lambda (return) :
            // on s'arrête donc « au premier problème trouvé ».
            if (nom.isEmpty() || prenom.isEmpty()) {
                afficher(lblMessage, false, "Le nom et le prénom sont obligatoires.");
                txtNom.requestFocus();
                return;
            }

            if (numero.length() != 6) {
                afficher(lblMessage, false, "Le numéro d'étudiant doit contenir exactement 6 chiffres.");
                txtNumero.requestFocus();
                return;
            }

            // Expression régulière d'un email : caractères@domaine.extension
            if (!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
                afficher(lblMessage, false, "L'adresse email n'est pas valide.");
                txtEmail.requestFocus();
                return;
            }

            if (cbFiliere.getValue() == null) {
                afficher(lblMessage, false, "Veuillez choisir une filière.");
                return;
            }

            if (groupeAnnee.getSelectedToggle() == null) {
                afficher(lblMessage, false, "Veuillez choisir l'année d'études.");
                return;
            }

            // -----------------------------------------------------------
            // ENREGISTREMENT DANS ORACLE AVEC HIBERNATE
            // -----------------------------------------------------------

            // Récupérer l'année sélectionnée.
            // getSelectedToggle() renvoie un Toggle : on le convertit (cast)
            // en RadioButton pour lire son texte.
            String annee = ((RadioButton) groupeAnnee.getSelectedToggle()).getText();

            // Vérifier si le numéro existe déjà dans la base.
            // On ne vérifie plus dans la liste JavaFX : Oracle est la référence.
            try {

                if (etudiantDAO.trouverParNumero(numero) != null) {
                    afficher(lblMessage, false,
                            "Ce numéro d'étudiant existe déjà dans la base.");
                    return;
                }

                // Créer un objet Etudiant avec les données du formulaire.
                Etudiant etudiant = new Etudiant(
                        nom.toUpperCase(),
                        prenom,
                        numero,
                        email,
                        cbFiliere.getValue(),
                        annee,
                        chkNews.isSelected(),
                        chkReglement.isSelected()
                );

                // Enregistrer l'étudiant dans Oracle.
                etudiantDAO.ajouter(etudiant);

                // Ajouter l'étudiant à la liste JavaFX après réussite de l'enregistrement.
                inscrits.add(etudiant);

                // Opérateur ternaire : si « nouveautés » est coché,
                // on ajoute une phrase au message.
                String suite = etudiant.isNews()
                        ? " Les nouveautés seront envoyées à " + email + "."
                        : "";

                afficher(lblMessage, true,
                        "Inscription enregistrée : "
                                + prenom + " " + nom
                                + ", " + annee
                                + " - " + etudiant.getFiliere()
                                + "." + suite);

                // Vider le formulaire après une inscription réussie.
                vider.run();

            } catch (Exception ex) {

                ex.printStackTrace();

                afficher(lblMessage, false,
                        "Erreur d'enregistrement dans Oracle : "
                                + ex.getMessage());
            }
        });

        // --- BONUS 1 : exporter la liste dans un fichier texte
        btnExporter.setOnAction(e -> {
            try {
                // Files.write écrit une ligne par élément de la liste.
                // On convertit les objets Etudiant en texte avec toString().
                List<String> lignes = inscrits.stream()
                        .map(Etudiant::toString)
                        .toList();

                Files.write(Path.of("inscriptions.txt"), lignes);

                afficher(lblMessage, true, "Liste exportée dans inscriptions.txt");

            } catch (IOException ex) {      // "ex" car "e" est déjà utilisé par la lambda du bouton
                afficher(lblMessage, false, "Export impossible : " + ex.getMessage());
            }
        });

        // --- BONUS 2 : supprimer l'étudiant sélectionné
        btnSupprimer.setOnAction(e -> {

            // l'élément actuellement sélectionné dans la ListView (ou null)
            Etudiant choisi = listeInscrits.getSelectionModel().getSelectedItem();

            if (choisi == null) {
                afficher(lblMessage, false, "Sélectionnez d'abord un étudiant dans la liste.");

            } else {
                try {
                    // Supprimer d'abord l'étudiant de la base de données.
                    etudiantDAO.supprimer(choisi.getId());

                    // Supprimer ensuite l'étudiant de la liste JavaFX.
                    // Le compteur se met à jour tout seul grâce au listener 3.3.
                    inscrits.remove(choisi);

                    afficher(lblMessage, true, "Inscription supprimée.");

                } catch (Exception ex) {
                    ex.printStackTrace();

                    afficher(lblMessage, false,
                            "Erreur lors de la suppression : " + ex.getMessage());
                }
            }
        });

        // Charger les étudiants déjà enregistrés dans Oracle.
        // On le fait après avoir initialisé les contrôles et les listeners.
        chargerEtudiants();
    }


    // ------------------------------------------------------------------
    // MÉTHODE UTILITAIRE
    // ------------------------------------------------------------------

    // Affiche un message : vert si succès, rouge si erreur.
    // Elle évite de répéter le choix de la couleur dans chaque message.
    private void afficher(Label label, boolean succes, String texte) {
        label.setTextFill(succes ? Color.GREEN : Color.RED);
        label.setText(texte);
    }


    /**
     * Charge les étudiants depuis Oracle.
     */
    private void chargerEtudiants() {

        try {

            // Récupérer tous les étudiants depuis la base.
            List<Etudiant> resultat = etudiantDAO.trouverTous();

            // Mettre à jour la liste JavaFX.
            inscrits.setAll(resultat);

            // Le listener 3.3 met automatiquement à jour le compteur.
            System.out.println(
                    "Chargement réussi : " + inscrits.size() + " étudiants."
            );

        } catch (Exception e) {

            e.printStackTrace();

            afficher(lblMessage, false,
                    "Erreur lors du chargement des étudiants : "
                            + e.getMessage());
        }
    }
}
