package controller.matiere;

import dao.MatiereDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.Enseignant;
import model.Matiere;
import model.enums.Filiere;
import model.enums.Niveau;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;

public class MatiereListController {

    @FXML private TableView<Matiere> tableMatiere;

    // Colonnes de données
    @FXML private TableColumn<Matiere, String> colNom;
    @FXML private TableColumn<Matiere, String> colEns;
    @FXML private TableColumn<Matiere, String> colNiveau;
    @FXML private TableColumn<Matiere, String> colFiliere;
    @FXML private TableColumn<Matiere, String> colMode;
    @FXML private TableColumn<Matiere, String> colType;
    @FXML private TableColumn<Matiere, String> colEval;

    // Colonnes d'actions (Boutons)
    @FXML private TableColumn<Matiere, Void> colEdit;
    @FXML private TableColumn<Matiere, Void> colDelete;

    // Filtres
    @FXML private ComboBox<Niveau> cbFilterNiveau;
    @FXML private ComboBox<Filiere> cbFilterFiliere;

    @FXML private Button btnAdd;

    private final MatiereDAO dao = new MatiereDAO();
    private final ObservableList<Matiere> data = FXCollections.observableArrayList(); // Contient TOUTES les données

    private Enseignant enseignant;

    /* INIT — reçoit l'enseignant connecté */
    public void init(Enseignant ens) {
        if (ens == null) {
            throw new IllegalArgumentException("L'objet Enseignant ne peut pas être null lors de l'initialisation.");
        }
        this.enseignant = ens;

        loadData();
        setupFilters();
        applyFilters();
    }


    @FXML
    public void initialize() {
        setupColumns();
        if (btnAdd != null) {
            btnAdd.setOnAction(e -> openForm(null));
        }
    }

    /* CHARGEMENT DES DONNÉES DEPUIS LE DAO */
    private void loadData() {
        if (enseignant == null) return;
        List<Matiere> list = dao.getByEnseignant(enseignant.getId());
        data.setAll(list);
    }

    /*  FILTRES — Configuration et Application */
    private void setupFilters() {
        // Peupler les ComboBox avec les compétences de l'enseignant
        cbFilterNiveau.getItems().setAll(enseignant.getNiveaux());
        cbFilterFiliere.getItems().setAll(enseignant.getFilieres());

        // Écouter les changements pour mettre à jour la vue immédiatement
        cbFilterNiveau.valueProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        cbFilterFiliere.valueProperty().addListener((obs, oldVal, newVal) -> applyFilters());
    }

    private void applyFilters() {

        // Crée une liste filtrée à partir de la liste complète 'data'
        ObservableList<Matiere> filtered = FXCollections.observableArrayList(data);

        // Application du filtre Niveau
        if (cbFilterNiveau.getValue() != null) {
            filtered = filtered.filtered(m -> m.getNiveau() == cbFilterNiveau.getValue());
        }

        // Application du filtre Filière
        if (cbFilterFiliere.getValue() != null) {
            filtered = filtered.filtered(m -> m.getFiliere() == cbFilterFiliere.getValue());
        }

        // Met à jour la TableView avec le résultat filtré
        tableMatiere.setItems(filtered);
    }

    /* CONFIGURATION DES CELLULES*/
    private void setupColumns() {
        // Propriétés simples
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        // Propriétés composées (Enseignant)
        colEns.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getEnseignant().getNom() + " " +
                                c.getValue().getEnseignant().getPrenom()
                ));

        // Propriétés Enum (affichage du nom)
        colNiveau.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNiveau().name()));
        colFiliere.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getFiliere().name()));
        colMode.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getModeProjet().name()));
        colType.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTypeProjet().name()));
        colEval.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getEvaluation().name()));

        addEditButton();
        addDeleteButton();
    }

    /* Méthode utilitaire pour créer les icônes */
    private ImageView createIcon(String path) {
        URL iconUrl = getClass().getResource(path);
        if (iconUrl != null) {
            ImageView icon = new ImageView(new Image(iconUrl.toExternalForm()));
            icon.setFitHeight(16);
            icon.setFitWidth(16);
            return icon;
        }
        return null;
    }

    /*BOUTON D'ÉDITION */
    private void addEditButton() {
        colEdit.setCellFactory(param -> new TableCell<>() {
            final Button btn = new Button();

            {
                ImageView editIcon = createIcon("/resources/icons/pen-to-square-solid-full.png");
                if (editIcon != null) {
                    btn.setGraphic(editIcon);
                    btn.getStyleClass().add("icon-button");
                } else {
                    System.err.println("Icône d'édition introuvable. Utilisant texte 'Mod.'.");
                    btn.setText("Mod.");
                }

                btn.setOnAction(e -> {
                    Matiere matiere = getTableRow().getItem();
                    if (matiere != null) {
                        openForm(matiere);
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                    setAlignment(Pos.CENTER);
                }
            }
        });
    }

    /*BOUTON DE SUPPRESSION */
    private void addDeleteButton() {
        colDelete.setCellFactory(param -> new TableCell<>() {
            final Button btn = new Button();

            {
                ImageView deleteIcon = createIcon("/resources/icons/trash-solid-full.png");
                if (deleteIcon != null) {
                    btn.setGraphic(deleteIcon);
                    btn.getStyleClass().add("icon-button");
                } else {
                    System.err.println("Icône de suppression introuvable. Utilisant texte 'Sup.'.");
                    btn.setText("Sup.");
                }

                btn.setOnAction(e -> {
                    Matiere matiere = getTableRow().getItem();
                    if (matiere != null) {
                        confirmDelete(matiere);
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                    setAlignment(Pos.CENTER);
                }
            }
        });
    }

    private void confirmDelete(Matiere m) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation de Suppression");
        alert.setHeaderText("Êtes-vous sûr de vouloir supprimer la matière " + m.getNom() + " ?");
        alert.setContentText("Cette action est irréversible.");

        Optional<ButtonType> res = alert.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            if (dao.delete(m.getId())) {
                Alert successAlert = new Alert(Alert.AlertType.INFORMATION, "Matière supprimée avec succès.");
                successAlert.showAndWait();
                refreshList();
            } else {
                System.err.println("Erreur lors de la suppression de la matière: " + dao.getLastError());
                Alert errorAlert = new Alert(Alert.AlertType.ERROR,
                        "Impossible de supprimer la matière. Elle est peut-être liée à des projets existants ou : " + dao.getLastError());
                errorAlert.showAndWait();
            }
        }
    }

    /*  OUVRIR FORMULAIRE */
    private void openForm(Matiere m) {
        try {
            final String fxmlPath = "/view/matiere/matiereform.fxml";
            URL fxmlUrl = getClass().getResource(fxmlPath);

            if (fxmlUrl == null) {
                throw new IOException("Fichier FXML introuvable: " + fxmlPath);
            }

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();

            MatiereFormController ctrl = loader.getController();

            if (enseignant == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR,
                        "Erreur interne : enseignant non initialisé.");
                alert.show();
                return;
            }

            // Transmet l'enseignant connecté et la référence à ce contrôleur pour le rafraîchissement
            ctrl.init(enseignant, this);

            if (m != null) ctrl.loadMatiere(m);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle(m == null ? "Créer une matière" : "Modifier matière");
            stage.show();

        } catch (IOException e) {
            System.err.println("Erreur de chargement du formulaire de matière: " + e.getMessage());
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur de chargement de la fenêtre du formulaire.");
            alert.show();
        }
    }

    /*  RAFRANCHISSEMENT DE LA LISTE */
    public void refreshList() {
        // 1. Recharger les données complètes (data) depuis la base de données
        loadData();
        // 2. Réappliquer les filtres actifs à la TableView
        applyFilters();
    }
}
